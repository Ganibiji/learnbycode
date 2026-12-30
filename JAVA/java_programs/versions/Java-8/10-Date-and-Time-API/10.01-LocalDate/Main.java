import java.time.*;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public class Main {
    public static void main(String[] args) {
        // A date without time or zone
        LocalDate date = LocalDate.of(2026, Month.JANUARY, 31);
        System.out.println(date);
        System.out.println(date.getDayOfWeek() + " day " + date.getDayOfYear() + " leap=" + date.isLeapYear());
        // Every operation returns a new LocalDate
        System.out.println(date.plusMonths(1));                  // clamped to the end of February
        System.out.println(date.minusWeeks(2));
        System.out.println(date.withDayOfMonth(1));
        System.out.println(date.with(TemporalAdjusters.lastDayOfYear()));
        System.out.println(date.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));
        System.out.println(ChronoUnit.DAYS.between(date, LocalDate.of(2026, 3, 1)));
        System.out.println(date);                                // unchanged: immutable
        date.datesUntil(date.plusDays(3)).forEach(System.out::println);   // Java 9
    }
}
