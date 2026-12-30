public class Main {
    static class Parent {
        static { System.out.println("Parent static init"); }
        { System.out.println("Parent instance block"); }
        Parent() { System.out.println("Parent constructor"); }
    }

    static class Child extends Parent {
        static final String CONSTANT = "compile-time constant";
        static int counter = init();
        { System.out.println("Child instance block"); }
        Child() { System.out.println("Child constructor"); }
        static int init() { System.out.println("Child static init"); return 1; }
    }

    public static void main(String[] args) throws Exception {
        // Watch when a class is actually initialised
        System.out.println(Child.CONSTANT);          // no initialisation
        Class<?> c = Child.class;                    // still none
        System.out.println("--- new Child()");
        new Child();
        System.out.println("--- second instance");
        new Child();
    }
}
