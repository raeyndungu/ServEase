public class ServiceUpdateTest {

    public static void main(String[] args) {

        ServiceDAO serviceDAO = new ServiceDAO();

        try {
            boolean updated = serviceDAO.updateService(
                4,
                "Mobile Phone Repair",
                "Electronics",
                "Phone screen, battery and charging repairs",
                1200.00
            );

            if (updated) {
                System.out.println("Service updated successfully!");
            } else {
                System.out.println("Service not found.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}