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

        // Add transitions (from assignment brief)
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

        // Test closure of state 3
        Set<State> closure3 = AutomatonHelpers.closure(fsa.getState("3"));
        System.out.print("Closure of state 3: ");
        for (State s : closure3) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Test closure of state 7
        Set<State> closure7 = AutomatonHelpers.closure(fsa.getState("7"));
        System.out.print("Closure of state 7: ");
        for (State s : closure7) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Test next from state 4 with input 'b'
        Set<State> nextFrom4 = AutomatonHelpers.next(fsa.getState("4"), 'b');
        System.out.print("Next from state 4 on 'b': ");
        for (State s : nextFrom4) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Test next from state 7 with input 'a'
        Set<State> nextFrom5 = AutomatonHelpers.next(fsa.getState("5"), 'a');
        System.out.print("Next from state 5 on 'a': ");
        for (State s : nextFrom5) {
            System.out.print(s.getName() + " ");
        }
        System.out.println();

        // Check if automaton is deterministic
        System.out.println("Is deterministic? " + AutomatonHelpers.isDeterministic(fsa));

        System.out.println("Testing 'abb' acceptance: " + AutomatonHelpers.accepts(fsa, "abb"));
        System.out.println("Testing 'aab' acceptance: " + AutomatonHelpers.accepts(fsa, "aab"));
        System.out.println("Testing 'bababb' acceptance: " + AutomatonHelpers.accepts(fsa, "bababb"));
        System.out.println("Testing 'ab' acceptance: " + AutomatonHelpers.accepts(fsa, "ab"));
        System.out.println("Testing 'aab' acceptance: " + AutomatonHelpers.accepts(fsa, "aab"));
        System.out.println("Testing 'abba' acceptance: " + AutomatonHelpers.accepts(fsa, "abba"));

    }
}
