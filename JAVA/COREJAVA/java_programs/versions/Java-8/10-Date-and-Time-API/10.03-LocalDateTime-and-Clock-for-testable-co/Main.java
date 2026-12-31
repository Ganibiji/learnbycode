import java.time.*;

public class Main {
    // Takes a Clock so that "now" can be controlled in tests
    static class Subscription {
        private final Clock clock;
        Subscription(Clock clock) { this.clock = clock; }
        boolean isExpired(LocalDateTime expiry) { return LocalDateTime.now(clock).isAfter(expiry); }
    }

    public static void main(String[] args) {
        LocalDateTime meeting = LocalDateTime.of(LocalDate.of(2026, 3, 10), LocalTime.of(14, 0));
        System.out.println(meeting);
        System.out.println(meeting.plusMinutes(90));
        System.out.println(meeting.toLocalDate() + " | " + meeting.toLocalTime());

        // A frozen clock gives repeatable results
        Clock fixed = Clock.fixed(Instant.parse("2026-03-11T00:00:00Z"), ZoneOffset.UTC);
        Subscription subscription = new Subscription(fixed);
        System.out.println(subscription.isExpired(meeting));
        System.out.println(subscription.isExpired(meeting.plusYears(1)));
    }
}
