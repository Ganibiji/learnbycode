import java.time.*;

public class Main {
    public static void main(String[] args) {
        // Period counts years, months and days
        Period age = Period.between(LocalDate.of(2000, 5, 20), LocalDate.of(2026, 3, 10));
        System.out.println(age + " -> " + age.getYears() + " years " + age.getMonths() + " months");

        // Duration counts hours, minutes and seconds
        Duration shift = Duration.between(LocalTime.of(22, 0), LocalTime.of(23, 45));
        System.out.println(shift + " = " + shift.toMinutes() + " minutes");

        Duration d = Duration.ofHours(49).plusSeconds(5);
        System.out.println(d.toDaysPart() + "d " + d.toHoursPart() + "h " + d.toSecondsPart() + "s");

        System.out.println(LocalDate.of(2026, 1, 1).plus(Period.ofMonths(2)));
        try {
            LocalDate.of(2026, 1, 1).plus(Duration.ofDays(1));    // a date has no seconds
        } catch (java.time.temporal.UnsupportedTemporalTypeException e) {
            System.out.println("Duration cannot be added to LocalDate");
        }
    }
}
