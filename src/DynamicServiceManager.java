import java.util.ArrayList;
import java.util.Scanner;

public class DynamicServiceManager {

    public static void main(String[] args) {
        ArrayList<String> services = new ArrayList<>();
        services.add("Haircut");
        services.add("House Cleaning");
        services.add("Plumbing");
        services.add("Electrical Repair");
        services.add("Carpentry");

        System.out.println("===== EXISTING SERVICES =====");
        for (String service : services) {
            System.out.println(service);
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a new service to add: ");
            String newService = scanner.nextLine().trim();
            if (newService.isEmpty()) {
                System.out.println("Service name cannot be empty.");
            } else if (services.contains(newService)) {
                System.out.println("This service already exists.");
            } else {
                services.add(newService);
                System.out.println("Service added successfully.");
            }

            System.out.print("Enter a service to remove: ");
            String serviceToRemove = scanner.nextLine().trim();
            if (services.remove(serviceToRemove)) {
                System.out.println(serviceToRemove + " was removed.");
            } else {
                System.out.println(serviceToRemove + " was not found.");
            }
        }

        System.out.println("===== UPDATED SERVICE CATALOGUE =====");
        for (String service : services) {
            System.out.println(service);
        }
        System.out.println("Total number of services: " + services.size());
    }
}