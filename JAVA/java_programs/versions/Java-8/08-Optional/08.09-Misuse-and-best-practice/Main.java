import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Compares poor and good ways of using Optional
        Optional<String> value = Optional.of("data");

        // Poor: a null check written with extra steps
        if (value.isPresent()) System.out.println(value.get());
        // Better
        value.ifPresent(System.out::println);

        // Poor: Optional of a collection
        Optional<List<String>> wrapped = Optional.empty();
        System.out.println(wrapped.orElse(List.of()).size());
        // Better: return an empty collection
        System.out.println(Collections.emptyList().size());

        // Never: a null Optional defeats the whole point
        Optional<String> broken = null;
        try {
            broken.isPresent();
        } catch (NullPointerException e) {
            System.out.println("never return null where Optional is declared");
        }

        // Primitive variants avoid boxing
        OptionalInt max = Arrays.stream(new int[]{3, 9, 2}).max();
        System.out.println(max.getAsInt());
    }
}
