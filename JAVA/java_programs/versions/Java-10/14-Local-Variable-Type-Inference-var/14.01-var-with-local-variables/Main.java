public class Main {
    public static void main(String[] args) {
        // The compiler takes the type from the value
        var count = 10;                 // int
        var price = 99.5;               // double
        var big = 10_000_000_000L;      // long
        var letter = 'J';               // char
        var name = "var";               // String
        var builder = new StringBuilder("x");

        System.out.println(((Object) count).getClass().getSimpleName());
        System.out.println(((Object) price).getClass().getSimpleName());
        System.out.println(((Object) big).getClass().getSimpleName());
        System.out.println(letter + " " + name + " " + builder.append('y'));

        count = 11;                     // same type is fine
        // count = "eleven";            // compile error: the type stays int
        System.out.println(count);
    }
}
