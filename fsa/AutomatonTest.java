import java.util.*;

public class AutomatonTest {
    public static void main(String[] args) {
        FiniteStateAutomaton fsa = new FiniteStateAutomaton();

        // Add states
        for (int i = 0; i <= 10; i++) {
            boolean isStart = (i == 0);
            boolean isAccepting = (i == 10);
            fsa.addState(String.valueOf(i), isStart, isAccepting);
        }

        // Add transitions
        fsa.addTransition("0", 'ε', "1");
        fsa.addTransition("0", 'ε', "7");
        fsa.addTransition("1", 'ε', "2");
        fsa.addTransition("1", 'ε', "4");
        fsa.addTransition("2", 'a', "3");
        fsa.addTransition("4", 'b', "5");
        fsa.addTransition("3", 'ε', "6");
        fsa.addTransition("5", 'ε', "6");
        fsa.addTransition("6", 'ε', "1");
        fsa.addTransition("6", 'ε', "7");
        fsa.addTransition("7", 'a', "8");
        fsa.addTransition("8", 'b', "9");
        fsa.addTransition("9", 'b', "10");

        // Print the FSA
        System.out.println();
        System.out.println("fsa:");
        System.out.println(fsa.toString());

        // Convert to DFA and print
        FiniteStateAutomaton dfa = AutomatonConverter.toDFA(fsa);
        System.out.println("Converted DFA:");
        System.out.println(dfa.toString());
        System.out.println();

        // Test closure of state 3
        Set<State> closure3 = AutomatonMethods.closure(fsa.getState("3"));
        System.out.print("Closure of state 3: ");
        for (State s : closure3) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();
  

        // Test next from state 4 with input 'b'
        Set<State> nextFrom4 = AutomatonMethods.next(fsa.getState("4"), 'b');
        System.out.print("Next from state 4 on 'b': ");
        for (State s : nextFrom4) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Test next from state 5 with input 'a'
        Set<State> nextFrom5 = AutomatonMethods.next(fsa.getState("5"), 'a');
        System.out.print("Next from state 5 on 'a': ");
        for (State s : nextFrom5) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Test next from DFA state q0 with input 'a'
        Set<State> dfanextFromq0 = AutomatonMethods.next(dfa.getState("q0"), 'a');
        System.out.print("Next from state q0 on 'a': ");
        for (State s : dfanextFromq0) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Test next from DFA state q1 with input 'a'
        Set<State> dfanextFromq1 = AutomatonMethods.next(dfa.getState("q1"), 'a');
        System.out.print("Next from state q1 on 'a': ");
        for (State s : dfanextFromq1) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();


        // Check if automaton is deterministic
        System.out.println("Is deterministic? " + AutomatonMethods.isDeterministic(fsa));
        System.out.println("Is DFA deterministic? " + AutomatonMethods.isDeterministic(dfa));
        System.out.println();

        // Test acceptance of various strings by both FSA and DFA
        System.out.println("Testing acceptance for FSA:");
        System.out.println("Testing 'abb' acceptance: " + AutomatonMethods.accepts(fsa, "abb"));
        System.out.println("Testing 'aab' acceptance: " + AutomatonMethods.accepts(fsa, "aab"));
        System.out.println("Testing 'bababb' acceptance: " + AutomatonMethods.accepts(fsa, "bababb"));
        System.out.println("Testing 'ab1c' acceptance: " + AutomatonMethods.accepts(fsa, "ab1c"));
        System.out.println("Testing 'aab' acceptance: " + AutomatonMethods.accepts(fsa, "aab"));
        System.out.println("Testing 'abba' acceptance: " + AutomatonMethods.accepts(fsa, "abba"));
        System.out.println();

        System.out.println("Testing acceptance for DFA:");
        System.out.println("Testing 'abb' acceptance: " + AutomatonMethods.accepts(dfa, "abb"));
        System.out.println("Testing 'aab' acceptance: " + AutomatonMethods.accepts(dfa, "aab"));
        System.out.println("Testing 'bababb' acceptance: " + AutomatonMethods.accepts(dfa, "bababb"));
        System.out.println("Testing 'ab1c' acceptance: " + AutomatonMethods.accepts(dfa, "ab1c"));
        System.out.println("Testing 'aab' acceptance: " + AutomatonMethods.accepts(dfa, "aab"));
        System.out.println("Testing 'abba1' acceptance: " + AutomatonMethods.accepts(dfa, "abba1"));

    }
}
