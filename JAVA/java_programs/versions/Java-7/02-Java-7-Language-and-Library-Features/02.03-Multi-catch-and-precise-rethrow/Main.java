import java.io.IOException;
import java.sql.SQLException;

public class Main {
    static void load(int source) throws IOException, SQLException {
        if (source == 1) throw new IOException("file missing");
        if (source == 2) throw new SQLException("database down");
        System.out.println("loaded");
    }

    // The compiler knows that only IOException or SQLException can be rethrown
    static void logAndRethrow(int source) throws IOException, SQLException {
        try {
            load(source);
        } catch (Exception e) {
            System.out.println("log: " + e.getMessage());
            throw e;
        }
    }

    public static void main(String[] args) {
        for (int source = 0; source <= 2; source++) {
            try {
                logAndRethrow(source);
            } catch (IOException | SQLException e) {      // multi-catch
                System.out.println("handled " + e.getClass().getSimpleName());
            }
        }
    }
}
