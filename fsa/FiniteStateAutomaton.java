import java.util.*;



public class FiniteStateAutomaton {
    private Set<State> states;
    private Set<State> acceptingStates;
    private State startingState;
    //private Set<Transition> transitions;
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

    public Set<State> getStateSet() {
        return this.states;
    } 

    public Set<Character> getAlphabet() {
        return this.alphabet;
    }

    public void addToAlphabet(char symbol) {
        this.alphabet.add(symbol);
    }


    public void addState(String name, boolean isStarting, boolean isAccepting) {
        State newState = new State(name, isStarting, isAccepting);
        this.states.add(newState);
        if (isStarting) {
            // Ensure only one starting state exists
            if (startingState != null) {
                throw new IllegalArgumentException("There can only be one starting state.");
            }
            this.startingState = newState;
        }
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
        currentState.addTransition(symbol, nextState);

        // Add symbol to alphabet if not already present and not epsilon
        if (!alphabet.contains(symbol) && symbol != 'ε') {
            this.addToAlphabet(symbol);
        }
    } 

    /* 
    public void addTransition(String fromStateName, char symbol, String toStateName) {
        Transition transition = new Transition(
            getState(fromStateName),
            symbol,
            getState(toStateName)
        );

        if (this.transitions == null) {
            this.transitions = new HashSet<>();
        }

        this.transitions.add(transition);


        // Add symbol to alphabet if not already present and not epsilon
        if (!this.alphabet.contains(symbol) && symbol != 'ε') {
            this.addToAlphabet(symbol);
        }
    }

    public Set<Transition> getTransitions() {
        return this.transitions;
    }

    public Set<State> getTransitionStates(State state, char symbol) {
        Set<State> result = new HashSet<>();
        for (Transition t : this.transitions) {
            if (t.getFromState().equals(state) && t.getSymbol() == symbol) {
                result.add(t.getToState());
            }
        }
        return result;
    }
    */
    
}


