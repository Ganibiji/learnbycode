import java.time.*;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        // Start from a fixed date
        LocalDate date = LocalDate.of(2025, 1, 31);
        System.out.println(date.plusMonths(1));
        System.out.println(date.getDayOfWeek());
        System.out.println(date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println(Duration.between(LocalTime.of(9, 0), LocalTime.of(17, 30)).toMinutes());
    }
}
