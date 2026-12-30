import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class Main {
    record Contact(String email, String name) {}

    // A custom gatherer: keeps the first element for each key
    static <T, K> Gatherer<T, ?, T> distinctBy(Function<T, K> key) {
        return Gatherer.ofSequential(
                () -> new HashSet<K>(),                               // state
                Gatherer.Integrator.ofGreedy((seen, element, downstream) -> {
                    if (seen.add(key.apply(element))) {
                        return downstream.push(element);              // false if downstream is done
                    }
                    return true;                                      // skip, keep going
                }));
    }

    public static void main(String[] args) {
        Stream.of(new Contact("a@x", "Asha"), new Contact("a@x", "Asha K"), new Contact("b@x", "Ben"))
                .gather(distinctBy(Contact::email))
                .forEach(System.out::println);
    }
}
