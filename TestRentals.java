
import java.sql.*;
public class TestRentals {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:src/main/java/database.db";
        try (Connection conn = DriverManager.getConnection(url)) {
            System.out.println("Select all inchiriere:");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM inchiriere");
            while (rs.next()) {
                System.out.print("ID: " + rs.getObject("id"));
                System.out.println(" | Masina: " + rs.getObject("masina"));
            }
        } catch (Exception e) {
            System.out.println("Table might not exist yet!");
            e.printStackTrace();
        }
    }
}

