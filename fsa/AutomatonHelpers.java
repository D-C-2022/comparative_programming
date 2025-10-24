import java.util.*;


// Helper class for FSA logic other than initialisation
public class AutomatonHelpers {

    // Return the ε-closure of a given state
    public static Set<State> closure(State state) {

        // Using LinkedHashSet to maintain insertion order
        Set<State> closureStates = new LinkedHashSet<>();

        // Using a stack for DFS to find all ε reachable states
        Stack<State> stack = new Stack<>();

        stack.push(state);

        while (!stack.isEmpty()) {
            State currentState = stack.pop();
            Set<State> eTransitions = currentState.nextState('ε');
            for (State eState : eTransitions) {
                // Only add if not already visited
                if (!closureStates.contains(eState)) {
                    closureStates.add(eState);
                    stack.push(eState);
                }
            }
        }
        return closureStates;
    }

    /*
    public static Set<State> next(State state, char symbol) {

        Set<State> result = new LinkedHashSet<>();
        Set<State> closureStates = closure(state);
        Set<State> nextStates = new LinkedHashSet<>();

        if (closureStates.isEmpty()) {
            result = dfa.getTransitionStates(state, symbol);
            result.addAll(nextStates);
            // For each of these states, get their closures
            for (State nextState : nextStates) {
                result.addAll(closure(nextState));
            }
        } else {
            // For each state in the closure, get their transitions for the symbol
            for (State s : closureStates) {
                nextStates.addAll(s.nextState(symbol));
            }
            for (State s : nextStates) {
                nextStates.addAll(closure(s));
            }
            result.addAll(nextStates);
        }
    }
    */


    // Return set of states reachable from given state on given (non empty) symbol
    public static Set<State> next(State state, char symbol) {

        // Using LinkedHashSet to maintain insertion order
        Set<State> result = new LinkedHashSet<>();
        Set<State> closureStates = closure(state);
        Set<State> nextStates = new LinkedHashSet<>();

        if (closureStates.isEmpty()) {
            nextStates = state.nextState(symbol);
            result.addAll(nextStates);
            // For each of these states, get their closures
            for (State nextState : nextStates) {
                result.addAll(closure(nextState));
            }
        } else {
            // For each state in the closure, get their transitions for the symbol
            for (State s : closureStates) {
                nextStates.addAll(s.nextState(symbol));
            }
            for (State s : nextStates) {
                nextStates.addAll(closure(s));
            }
            result.addAll(nextStates);
        }

        

        // Get transitions for the given (non empty) symbol
        //Set<State> nextStates = state.nextState(symbol);
        //result.addAll(nextStates);
     
        return result;
    }
    

    // Check if the FSA accepts the given input string
    public static boolean accepts(FiniteStateAutomaton fsa, String input) {

        State startingState = fsa.getStartingState();
        if (startingState == null) {
            throw new IllegalStateException("The FSA must have a starting state.");
        }

        // Start traversal from the starting state and its closure
        Set<State> currentStates = new LinkedHashSet<>();
        currentStates.add(startingState);
        //currentStates.addAll(AutomatonHelpers.closure(startingState));

        for (char symbol : input.toCharArray()) {
            Set<State> nextStates = new LinkedHashSet<>();
            // For each current state, get the next states for the input symbol
            for (State state : currentStates) {
                nextStates.addAll(AutomatonHelpers.next(state, symbol));
            }
            currentStates = nextStates;
        }

        // Check if any final state(s) is accepting
        for (State state : currentStates) {
            if (state.isAccepting()) {
                return true;
            }
        }
        return false;
    }


    // Check if the FSA is deterministic
    public static boolean isDeterministic(FiniteStateAutomaton fsa) {

        // Check each state for transitions
        for (State state : fsa.getStateSet()) {
            for (char symbol : fsa.getAlphabet()) {

                Set<State> transitions = state.nextState(symbol);

                // Must have exactly one transition for each symbol
                if (transitions != null && transitions.size() > 1) {
                    return false;
                }
            }

            // No ε-transitions allowed in DFA
            if (state.nextState('ε').size() > 0) {
                return false;
            }
        }
        return true;
    }
    
}
