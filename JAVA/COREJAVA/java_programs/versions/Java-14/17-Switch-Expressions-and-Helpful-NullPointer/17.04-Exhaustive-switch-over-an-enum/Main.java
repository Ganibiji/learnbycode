public class Main {
    enum Status { NEW, PAID, SHIPPED, CANCELLED }

    static String next(Status s) {
        // Without default, adding a new constant makes this fail to compile: a good thing.
        return switch (s) {
            case NEW -> "collect payment";
            case PAID -> "pack";
            case SHIPPED -> "await delivery";
            case CANCELLED -> "refund";
        };
    }

    public static void main(String[] args) {
        for (Status s : Status.values()) {
            System.out.println(s + " -> " + next(s));
        }
        try {
            next(null);
        } catch (NullPointerException e) {
            System.out.println("null selector still throws NPE");
        }
    }
}
