public class Main {
    // Nested records to produce a null in the middle of a chain
    record City(String name) {}
    record Address(City city) {}
    record Person(Address address) {}

    static void report(Runnable action) {
        try {
            action.run();
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Person person = new Person(new Address(null));
        try {
            // The message names exactly what was null
            System.out.println(person.address().city().name().length());
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        String[][] grid = new String[1][];
        try {
            grid[0][0] = "x";
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        Integer boxed = null;
        try {
            int value = boxed;                 // hidden unboxing call
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
