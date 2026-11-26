import java.util.ArrayList;

public class ServiceManagement {

    public static void main(String[] args) {
        ArrayList<String> services = new ArrayList<>();
        services.add("Haircut");
        services.add("House Cleaning");
        services.add("Plumbing");
        services.add("Electrical Repair");
        services.add("Painting");

        System.out.println("===== AVAILABLE SERVICES =====");
        for (String service : services) {
            System.out.println(service);
        }

        services.add("Photography");
        services.remove("Plumbing");
        services.add("Carpentry");

        if (services.contains("Painting")) {
            System.out.println("Painting is available.");
        } else {
            System.out.println("Painting is not available.");
        }
        System.out.println("===== UPDATED SERVICE CATALOGUE =====");
        for (String service : services) {
            System.out.println(service);
        }
        System.out.println("Total number of services: " + services.size());
    }
}