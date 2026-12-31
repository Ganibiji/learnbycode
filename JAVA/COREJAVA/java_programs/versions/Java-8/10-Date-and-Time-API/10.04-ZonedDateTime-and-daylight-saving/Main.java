import java.time.*;

public class Main {
    public static void main(String[] args) {
        // A zone with daylight saving time
        ZoneId newYork = ZoneId.of("America/New_York");

        // The clocks jump forward on 8 March 2026: 02:30 does not exist
        ZonedDateTime gap = ZonedDateTime.of(LocalDateTime.of(2026, 3, 8, 2, 30), newYork);
        System.out.println(gap);

        // Adding one DAY keeps the wall time; adding 24 HOURS keeps the elapsed time
        ZonedDateTime before = ZonedDateTime.of(LocalDateTime.of(2026, 3, 7, 12, 0), newYork);
        System.out.println(before.plusDays(1));
        System.out.println(before.plusHours(24));

        // Clocks fall back on 1 November 2026: 01:30 happens twice
        ZonedDateTime first = ZonedDateTime.of(LocalDateTime.of(2026, 11, 1, 1, 30), newYork);
        System.out.println(first);
        System.out.println(first.withLaterOffsetAtOverlap());
    }
}
