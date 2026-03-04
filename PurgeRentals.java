
import java.sql.*;
public class PurgeRentals {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:src/main/java/database.db";
        try (Connection conn = DriverManager.getConnection(url)) {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM inchiriere");
            System.out.println("Purged inchiriere table of corrupt records.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

