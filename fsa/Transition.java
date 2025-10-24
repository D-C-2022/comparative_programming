public class Transition {
    private State fromState;
    private char symbol;
    private State toState;

    public Transition(State fromState, char symbol, State toState) {
        if (fromState == null || toState == null) {
            throw new IllegalArgumentException("FromState and ToState cannot be null.");
        }
        
        this.fromState = fromState;
        this.symbol = symbol;
        this.toState = toState;
    }

    public State getFromState() {
        return fromState;
    }

    public char getSymbol() {
        return symbol;
    }

    public State getToState() {
        return toState;
    }

    // Return transition in readable format as "{fromState, symbol, toState}"
    @Override
    public String toString() {
        return 
                fromState.getName() +
                " ---- '" + symbol +
                "' ----> " + toState.getName();
    }


    // To help compare to prevent duplicate transitions
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        Transition other = (Transition) obj;
        return this.symbol == other.symbol && this.fromState.equals(other.fromState) && this.toState.equals(other.toState);    
    }
}
