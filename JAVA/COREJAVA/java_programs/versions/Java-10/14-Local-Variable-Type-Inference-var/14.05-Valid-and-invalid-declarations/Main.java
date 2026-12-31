import java.util.function.BiFunction;

public class Main {
    // var field = 1;                       // not allowed for fields

    public static void main(String[] args) {
        // Where var is allowed, and where it is not
        var number = 1;                     // valid
        var array = new int[]{1, 2, 3};     // valid
        var casted = (Runnable) () -> System.out.println("cast gives the lambda a type");
        BiFunction<Integer, Integer, Integer> add = (var a, var b) -> a + b;   // Java 11

        // var x;                           // cannot infer: no initialiser
        // var n = null;                    // cannot infer: null has no type
        // var f = () -> 1;                 // lambda needs an explicit target type
        // var m = Main::main;              // method reference needs a target type
        // var arr = {1, 2};                // array initialiser needs a type
        // var a = 1, b = 2;                // no compound declaration

        var var = "var is a reserved type name, not a keyword";
        casted.run();
        System.out.println(number + array.length + add.apply(2, 3));
        System.out.println(var);
    }
}
