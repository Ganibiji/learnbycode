public class Main {
    // File is allowed by both sealed interfaces
    sealed interface Readable permits File, Socket {}
    sealed interface Writable permits File, Console {}

    static final class File implements Readable, Writable {}
    static final class Socket implements Readable {}
    static final class Console implements Writable {}

    static void use(Object o) {
        System.out.println(o.getClass().getSimpleName()
                + " readable=" + (o instanceof Readable)
                + " writable=" + (o instanceof Writable));
    }

    public static void main(String[] args) {
        use(new File());
        use(new Socket());
        use(new Console());
    }
}
