public class Main {
    @FunctionalInterface
    interface Parser<T> {
        T parse(String raw) throws Exception;          // a custom interface may declare checked exceptions

        // Wraps the parser so a failure returns a fallback value
        default Parser<T> orDefault(T fallback) {
            return raw -> {
                try {
                    return parse(raw);
                } catch (Exception e) {
                    return fallback;
                }
            };
        }
    }

    public static void main(String[] args) throws Exception {
        // strict throws on bad input, lenient returns -1
        Parser<Integer> strict = Integer::parseInt;
        Parser<Integer> lenient = strict.orDefault(-1);

        System.out.println(strict.parse("42"));
        System.out.println(lenient.parse("forty two"));
        System.out.println(lenient.parse("7"));
    }
}
