import java.sql.SQLException;
import java.util.ArrayList;

public class AddServiceTest {

    public static void main(String[] args) {

        ServiceDAO serviceDAO = new ServiceDAO();

        // Replace 1 with Brian's actual user_id from Workbench.
        int providerId = 1;

        try {

            boolean added = serviceDAO.addService(
                providerId,
                "Phone Repair",
                "Electronics",
                "Phone screen and charging repairs",
                1200.00
            );

            if (added) {
                System.out.println("Service added successfully!");
            }

            System.out.println("\n===== UPDATED CATALOGUE =====");

            ArrayList<Service> services =
                serviceDAO.getAllServices();

            for (Service service : services) {
                service.displayDetails();
                System.out.println("---------------------");
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("Validation error: " + e.getMessage());
        }
    }
}