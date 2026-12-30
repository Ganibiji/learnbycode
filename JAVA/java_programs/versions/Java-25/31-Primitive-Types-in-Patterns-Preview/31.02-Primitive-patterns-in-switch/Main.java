public class Main {
    static String status(int code) {
        return switch (code) {
            case 200 -> "ok";
            case 404 -> "not found";
            // A primitive type pattern with a guard
            case int c when c >= 500 -> "server error " + c;
            case int c -> "status " + c;
        };
    }

    public static void main(String[] args) {
        for (int c : new int[]{200, 404, 503, 302}) System.out.println(status(c));
    }
}
