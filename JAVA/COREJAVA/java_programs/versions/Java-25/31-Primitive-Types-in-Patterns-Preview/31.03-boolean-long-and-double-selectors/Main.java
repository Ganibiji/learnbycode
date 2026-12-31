public class Main {
    public static void main(String[] args) {
        boolean premium = true;
        // switch on boolean, long and double
        System.out.println(switch (premium) {
            case true -> "priority queue";
            case false -> "normal queue";
        });

        long bytes = 5_000_000_000L;
        System.out.println(switch (bytes) {
            case 0L -> "empty";
            case long b when b > 1_000_000_000L -> "larger than 1 GB";
            case long b -> b + " bytes";
        });

        double reading = 0.5;
        System.out.println(switch (reading) {
            case 0.0 -> "idle";
            case 0.5 -> "half load";
            default -> "other";
        });
    }
}
