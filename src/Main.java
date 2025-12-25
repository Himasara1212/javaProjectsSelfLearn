import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main {

    static final String DB_URL = "jdbc:mysql://localhost:3306/text";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter text: ");
            String text = sc.nextLine();

            String sql = "INSERT INTO save (text) VALUES (?)";

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement pst = conn.prepareStatement(sql)) {

                pst.setString(1, text);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println("Saved successfully!");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}
