import java.time.*;

public class Main {
    public static void main(String[] args) {
        // 6 pm in India
        ZonedDateTime india = ZonedDateTime.of(
                LocalDateTime.of(2026, 6, 15, 18, 0), ZoneId.of("Asia/Kolkata"));

        // The same moment shown in other zones
        System.out.println(india);
        System.out.println(india.withZoneSameInstant(ZoneId.of("Europe/London")));
        System.out.println(india.withZoneSameInstant(ZoneId.of("Asia/Tokyo")));
        System.out.println(india.withZoneSameLocal(ZoneId.of("Asia/Tokyo")));   // different instant!

        Instant stored = india.toInstant();                  // what goes into the database
        System.out.println(stored);
        System.out.println(stored.atOffset(ZoneOffset.ofHoursMinutes(5, 30)));
    }
}
