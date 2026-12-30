import java.time.LocalDate;

public class Main {
    // The interface has one abstract method, so a lambda works
    interface AuditLogger {
        String source();

        default String info(String message)  { return format("INFO", message); }
        default String error(String message) { return format("ERROR", message); }

        // shared by the default methods, invisible to implementers and callers
        private String format(String level, String message) {
            return stamp() + " " + level + " [" + source() + "] " + message;
        }

        private static String stamp() { return LocalDate.of(2026, 1, 1).toString(); }
    }

    public static void main(String[] args) {
        AuditLogger log = () -> "billing";
        System.out.println(log.info("invoice created"));
        System.out.println(log.error("payment declined"));
    }
}
