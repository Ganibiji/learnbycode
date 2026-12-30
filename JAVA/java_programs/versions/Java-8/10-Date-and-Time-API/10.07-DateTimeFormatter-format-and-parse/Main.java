import java.time.*;
import java.time.format.*;
import java.util.Locale;

public class Main {
    static final DateTimeFormatter DISPLAY =                 // immutable, safe to share
            DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.ENGLISH);

    public static void main(String[] args) {
        // Format a date-time as text, then parse text back
        LocalDateTime when = LocalDateTime.of(2026, 7, 4, 8, 5);
        System.out.println(when.format(DISPLAY));
        System.out.println(when.format(DateTimeFormatter.ISO_DATE_TIME));
        System.out.println(when.format(DateTimeFormatter.ofPattern("EEEE dd/MM/yy hh:mm a", Locale.ENGLISH)));
        System.out.println(LocalDateTime.parse("04 Jul 2026, 08:05", DISPLAY));

        // STRICT rejects impossible dates such as 30 February
        DateTimeFormatter strict = DateTimeFormatter.ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            LocalDate.parse("30-02-2026", strict);
        } catch (DateTimeParseException e) {
            System.out.println("invalid date rejected");
        }
    }
}
