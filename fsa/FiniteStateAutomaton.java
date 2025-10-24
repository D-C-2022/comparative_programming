import java.util.*;



public class FiniteStateAutomaton {
    private Set<State> states;
    private Set<State> acceptingStates;
    private State startingState;
    private Set<Character> alphabet;

    public FiniteStateAutomaton() {
        this.states = new HashSet<>();
        this.acceptingStates = new HashSet<>();
        this.startingState = null;
        this.alphabet = new HashSet<>();
    }

    public State getState(String name) {
        for (State state : states) {
            if (state.getName().equals(name)) {
                return state;
            }
        }
        return null;
    }

    public State getStartingState() {
        return this.startingState;
    }

    public Set<State> getAcceptingStates() {
        return this.acceptingStates;
    }

    public Set<State> getStateSet() {
        return this.states;
    } 

    public Set<Character> getAlphabet() {
        return this.alphabet;
    }

    public void addToAlphabet(char symbol) {
        this.alphabet.add(symbol);
    }

    public void addState(State state) {

        if (state.isStarting()) {
            // Ensure only one starting state exists
            if (startingState != null) {
                throw new IllegalArgumentException("There can only be one starting state.");
            }
            this.startingState = state;
        }

        this.states.add(state);

        if (state.isAccepting()) {
            this.acceptingStates.add(state);
        }

        // Populate alphabet from state's transitions
        for (Transition transition : state.getTransitions()) {
            char symbol = transition.getSymbol();
            if (!this.alphabet.contains(symbol) && symbol != 'ε') {
                this.addToAlphabet(symbol);
            }
        }

    }


    public void addState(String name, boolean isStarting, boolean isAccepting) {
        State newState = new State(name, isStarting, isAccepting);
        if (isStarting) {
            // Ensure only one starting state exists
            if (startingState != null) {
                throw new IllegalArgumentException("There can only be one starting state.");
            }
            this.startingState = newState;
        }

        this.states.add(newState);
        if (isAccepting) {
            this.acceptingStates.add(newState);
        }
    }


    
    public void addTransition(String currentStateName, char symbol, String nextStateName) {
        State currentState = getState(currentStateName);
        State nextState = getState(nextStateName);
        Set<Character> alphabet = this.getAlphabet();

        if (currentState == null || nextState == null) {
            throw new IllegalArgumentException("States must be added before adding transitions.");
        }
        Transition transition = new Transition(currentState, symbol, nextState);
        currentState.addTransition(transition);

        // Add symbol to alphabet if not already present and not epsilon
        if (!alphabet.contains(symbol) && symbol != 'ε') {
            this.addToAlphabet(symbol);
        }
    } 
    

    // String representation of the FSA
    // FiniteStateAutomaton {
    // States: {state1, state2, ...}
    // Starting State: X
    // Accepting States: {stateA, stateB, ...}
    // Alphabet: [a, b, ...]
    // Transitions:
    //   state1 --a--> state2
    //   state2 --b--> state3
    // }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FiniteStateAutomaton {\n");
        sb.append("States: {");
        // Write out in a list format
        for (State state : states) {
            sb.append(state.getName()).append(", ");
        }
        if (!states.isEmpty()) {
            sb.setLength(sb.length() - 2); // Remove last comma and space
        }
        sb.append("}\n"); 
        sb.append("Starting State: ").append(startingState != null ? startingState.getName() : "null").append("\n");
        sb.append("Accepting States: ");
        for (State state : acceptingStates) {
            sb.append(state.getName()).append(", ");
        }
        if (!acceptingStates.isEmpty()) {
            sb.setLength(sb.length() - 2); // Remove last comma and space
        }
        sb.append("\n");
        sb.append("Alphabet: ").append(alphabet.toString()).append("\n");

        sb.append("Transitions:\n");
        for (State state : states) {
            for (Transition transition : state.getTransitions()) {
                sb.append("  ").append(transition.toString()).append("\n");
            }
        }
        sb.append("}");

        return sb.toString();
    }
}


