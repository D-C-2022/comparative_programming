import java.util.*;

public class AutomatonConverter {
    public static FiniteStateAutomaton toDFA(FiniteStateAutomaton fsa) {

        if (AutomatonMethods.isDeterministic(fsa)) {
            return fsa; // Already a DFA
        }
        
        FiniteStateAutomaton dfa = new FiniteStateAutomaton();
        for (char symbol : fsa.getAlphabet()) {
            dfa.addToAlphabet(symbol);
        }
        Map<Set<State>, State> stateMap = new HashMap<>();
        Queue<Set<State>> queue = new LinkedList<>();
        int stateCounter = 0;

        // Start with the ε-closure of the starting state
        Set<State> startSet = new LinkedHashSet<>();
        startSet.add(fsa.getStartingState());
        startSet.addAll(AutomatonMethods.closure(fsa.getStartingState()));

        // Create the starting state for the DFA
        State dfaStartState = new State("q" + stateCounter, true, hasAcceptingState(startSet));
        dfa.addState(dfaStartState);
        stateMap.put(startSet, dfaStartState);
        queue.add(startSet);
        stateCounter++;

        // Process each set of NFA states
        while (!queue.isEmpty()) {
            Set<State> currentSet = queue.poll();
            State currentDFAState = stateMap.get(currentSet);

            // For each symbol in the alphabet
            for (char symbol : fsa.getAlphabet()) {
                Set<State> nextSet = new LinkedHashSet<>();

                // Get the next states for each state in the current set
                for (State nfaState : currentSet) {
                    nextSet.addAll(AutomatonMethods.next(nfaState, symbol));
                }

                if (nextSet.isEmpty()) {
                    continue; // No transition for this symbol
                }

                // Get the ε-closure of the next set
                Set<State> closureSet = new LinkedHashSet<>();
                for (State state : nextSet) {
                    closureSet.add(state);
                    closureSet.addAll(AutomatonMethods.closure(state));
                }

                // Check if this set of states already has a corresponding DFA state
                State dfaState = stateMap.get(closureSet);
                if (dfaState == null) {
                    // Create a new DFA state
                    dfaState = new State("q" + stateCounter, false, hasAcceptingState(closureSet));
                    dfa.addState(dfaState);
                    stateMap.put(closureSet, dfaState);
                    queue.add(closureSet);
                    stateCounter++;
                }

                // Add the transition to the DFA
                Transition transition = new Transition(currentDFAState, symbol, dfaState);
                currentDFAState.addTransition(transition);
            }
        }


        return dfa;
    }

    private static boolean hasAcceptingState(Set<State> states) {
        for (State state : states) {
            if (state.isAccepting()) {
                return true;
            }
        }
        return false;
    }

}
