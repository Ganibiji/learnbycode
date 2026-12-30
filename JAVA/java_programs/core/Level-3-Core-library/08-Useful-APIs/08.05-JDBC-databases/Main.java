import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/shop";
        // Open the connection and prepare the query
        try (Connection con = DriverManager.getConnection(url, "user", System.getenv("DB_PASSWORD"));
             PreparedStatement ps = con.prepareStatement("select name from product where price < ?")) {
            // Fill the ? placeholder, then read the rows
            ps.setInt(1, 100);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) System.out.println(rs.getString("name"));
            }
        }
    }
}
