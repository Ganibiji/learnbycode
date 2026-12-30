import java.text.SimpleDateFormat;
import java.time.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Legacy: mutable and zero-based months
        Calendar calendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        calendar.clear();
        calendar.set(2026, Calendar.JANUARY, 15);           // JANUARY == 0
        Date legacy = calendar.getTime();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");   // NOT thread safe
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        System.out.println(format.format(legacy));

        legacy.setTime(legacy.getTime() + 86_400_000L);     // anyone holding it sees the change
        System.out.println(format.format(legacy));

        // Bridge to java.time through Instant
        Instant instant = legacy.toInstant();
        LocalDate modern = instant.atZone(ZoneOffset.UTC).toLocalDate();
        System.out.println(modern);
        System.out.println(Date.from(instant).equals(legacy));
        System.out.println(java.sql.Date.valueOf(modern));
    }
}
