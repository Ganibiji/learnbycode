public class Main {
    public static void main(String[] args) {
        int marks = 72;
        // Only the first true branch runs
        if (marks >= 75) System.out.println("Distinction");
        else if (marks >= 40) System.out.println("Pass");
        else System.out.println("Fail");

        String day = "SAT";
        // switch returns a value directly
        String kind = switch (day) {
            case "SAT", "SUN" -> "Weekend";
            default -> "Weekday";
        };
        System.out.println(kind);
    }
}
