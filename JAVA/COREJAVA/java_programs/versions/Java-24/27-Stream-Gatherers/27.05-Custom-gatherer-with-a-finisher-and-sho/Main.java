import java.util.*;
import java.util.stream.*;

public class Main {
    /** Groups consecutive log lines into sessions that end at "logout". */
    static Gatherer<String, ?, List<String>> sessions() {
        class State { List<String> current = new ArrayList<>(); }
        return Gatherer.ofSequential(
                // State, integrator and finisher make up a gatherer
                State::new,
                (state, line, downstream) -> {
                    state.current.add(line);
                    if (line.equals("logout")) {
                        List<String> done = state.current;
                        state.current = new ArrayList<>();
                        return downstream.push(done);
                    }
                    return true;
                },
                (state, downstream) -> {                      // finisher: flush the incomplete group
                    if (!state.current.isEmpty()) downstream.push(state.current);
                });
    }

    /** Emits elements until the running total would exceed the budget. */
    static Gatherer<Integer, ?, Integer> upTo(int budget) {
        return Gatherer.ofSequential(
                () -> new int[1],
                (total, price, downstream) ->
                        (total[0] += price) <= budget && downstream.push(price));
    }

    public static void main(String[] args) {
        System.out.println(Stream.of("login", "buy", "logout", "login", "view").gather(sessions()).toList());
        System.out.println(Stream.of(40, 30, 50, 5).gather(upTo(100)).toList());
        System.out.println(Stream.iterate(10, n -> n + 10).gather(upTo(60)).toList());   // terminates
    }
}
