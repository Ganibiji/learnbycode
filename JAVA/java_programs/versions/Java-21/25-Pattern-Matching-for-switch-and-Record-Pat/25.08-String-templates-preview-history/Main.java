public class Main {
    public static void main(String[] args) {
        String name = "Asha";
        int items = 3;

        // This line does not compile on current Java
        // Java 21 preview syntax (gone from Java 23 onwards)
        System.out.println(STR."\{name} has \{items} items");

        // What to use instead
        System.out.println("%s has %d items".formatted(name, items));
    }
}
