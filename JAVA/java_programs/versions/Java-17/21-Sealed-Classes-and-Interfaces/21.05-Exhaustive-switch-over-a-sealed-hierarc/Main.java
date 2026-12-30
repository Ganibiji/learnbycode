public class Main {
    // A result is exactly one of three cases
    sealed interface Result<T> {}
    record Success<T>(T value) implements Result<T> {}
    record Failure<T>(String code, String message) implements Result<T> {}
    record Pending<T>() implements Result<T> {}

    static <T> String render(Result<T> result) {
        // No default needed: all cases are covered
        return switch (result) {
            case Success<T> s -> "200 " + s.value();
            case Failure<T> f -> f.code() + " " + f.message();
            case Pending<T> p -> "202 try later";
        };
    }

    public static void main(String[] args) {
        System.out.println(render(new Success<>("order 17")));
        System.out.println(render(new Failure<String>("404", "not found")));
        System.out.println(render(new Pending<String>()));
    }
}
