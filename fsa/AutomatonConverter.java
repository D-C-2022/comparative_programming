import java.util.*;

public class AutomatonConverter {
    public static FiniteStateAutomaton toDFA(FiniteStateAutomaton fsa) {

        if (AutomatonHelpers.isDeterministic(fsa)) {
            return fsa; // Already a DFA
        }
        
        FiniteStateAutomaton dfa = new FiniteStateAutomaton();





        return dfa;
    }

}
