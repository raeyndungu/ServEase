import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            System.out.println(
                "SUCCESS: Connected to ServEase database!"
            );

            System.out.println(
                "Database: " + connection.getCatalog()
            );

        } catch (IllegalStateException e) {

            System.out.println("Configuration error: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}