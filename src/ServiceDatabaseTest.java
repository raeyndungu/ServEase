import java.sql.SQLException;
import java.util.ArrayList;

public class ServiceDatabaseTest {

    public static void main(String[] args) {

        ServiceDAO serviceDAO = new ServiceDAO();

        try {

            ArrayList<Service> services =
                serviceDAO.getAllServices();

            System.out.println("===== SERVEASE SERVICE CATALOGUE =====");

            for (Service service : services) {
                System.out.println();

                service.displayDetails();

                System.out.println("-----------------------------");
            }

            System.out.println(
                "Total Available Services: " + services.size()
            );

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());

        } catch (IllegalStateException e) {

            System.out.println("Configuration error: " + e.getMessage());
        }
    }
}