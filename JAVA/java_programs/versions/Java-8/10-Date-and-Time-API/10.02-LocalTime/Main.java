import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        // A time of day without a date
        LocalTime open = LocalTime.of(9, 30);
        LocalTime close = LocalTime.parse("18:15");

        System.out.println(open + " to " + close);
        System.out.println(open.plusHours(16));                       // wraps past midnight
        System.out.println(close.isAfter(open));
        System.out.println(ChronoUnit.MINUTES.between(open, close));
        System.out.println(close.truncatedTo(ChronoUnit.HOURS));
        System.out.println(isOpen(LocalTime.NOON, open, close) + " " + isOpen(LocalTime.MIDNIGHT, open, close));
    }

    static boolean isOpen(LocalTime t, LocalTime from, LocalTime to) {
        return !t.isBefore(from) && t.isBefore(to);                   // half-open range
    }
}
