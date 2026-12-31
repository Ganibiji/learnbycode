import java.util.*;

public class Main {
    static void show(Object o) { System.out.println("Object overload"); }
    static void show(String s) { System.out.println("String overload"); }
    static void show(long n)   { System.out.println("long overload"); }
    static void show(int n)    { System.out.println("int overload"); }

    public static void main(String[] args) {
        // Overloads are chosen by the declared type, so var can change the call
        Object explicit = "text";
        var inferred = "text";
        show(explicit);                 // static type Object
        show(inferred);                 // static type String

        long wanted = 5;
        var got = 5;                    // int, not long
        show(wanted);
        show(got);

        var bytes = 200;
        System.out.println(bytes + bytes);

        List<String> flexible = new ArrayList<>();   // code against the interface
        flexible = new LinkedList<>();               // allowed
        var rigid = new ArrayList<String>();
        // rigid = new LinkedList<>();               // compile error: type is ArrayList
        System.out.println(flexible.getClass().getSimpleName() + " " + rigid.getClass().getSimpleName());
    }
}
