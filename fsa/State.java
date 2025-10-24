import java.util.*;

public class State {
    private String name;
    private boolean isStarting;
    private boolean isAccepting;
    private List<Transition> transitions;

    
    public State(String name, boolean isStarting, boolean isAccepting) {
        this.name = name;
        this.isStarting = isStarting;
        this.isAccepting = isAccepting;
        this.transitions = new ArrayList<>();
    }

    
    public void addTransition(Transition transition) {
        if (transition == null) {
            throw new IllegalArgumentException("Transition cannot be null.");
        }

        // Don't allow duplicate transitions
        if (transitions.contains(transition)) {
            throw new IllegalArgumentException("Transition already exists.");
        }

        transitions.add(transition);
    }
    

    public List<Transition> getTransitions() {
        return this.transitions;
    }


    public Set<State> getNextStates(char symbol) {
        Set<State> nextStates = new HashSet<>();
        for (Transition transition : transitions) {
            if (transition.getSymbol() == symbol) {
                nextStates.add(transition.getToState());
            }
        }
        return nextStates;
    }


    public boolean isStarting() {
        return this.isStarting;
    }

    public boolean isAccepting() {
        return this.isAccepting;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "'" + name + '\'';
    }

}
