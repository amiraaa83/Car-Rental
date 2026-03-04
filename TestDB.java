
import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:src/main/java/database.db";
        try (Connection conn = DriverManager.getConnection(url)) {
            System.out.println("Select all ids:");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM masina");
            while (rs.next()) {
                System.out.print(rs.getObject("id") + " (Type: " + rs.getObject("id").getClass().getName() + "), ");
            }
            System.out.println("\nTrying String bind:");
            PreparedStatement pst = conn.prepareStatement("DELETE FROM masina WHERE id = ?");
            pst.setString(1, "1");
            int rows = pst.executeUpdate();
            System.out.println("String bind deleted: " + rows);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

