import java.util.*;

public class State {
    private String name;
    private boolean isStarting;
    private boolean isAccepting;
    private Map<Character, Set<State>> transitions;

    public State(String name, boolean isStarting, boolean isAccepting) {
        this.name = name;
        this.isStarting = isStarting;
        this.isAccepting = isAccepting;
        this.transitions = new HashMap<>();
    }

    
    public void addTransition(char symbol, State toState) {
        if (!this.transitions.containsKey(symbol)) {
                this.transitions.put(symbol, new HashSet<>());
        }
        this.transitions.get(symbol).add(toState);
    }
    

    public Set<State> nextState(char symbol) {
        Set<State> nextStates = this.transitions.get(symbol);
        if (nextStates == null) {
            nextStates = new HashSet<>();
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

}
