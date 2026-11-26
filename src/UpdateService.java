import java.util.ArrayList;
import java.util.Scanner;

public class UpdateService {

    public static void main(String[] args) {
        ArrayList<String> services = new ArrayList<>();
        services.add("Haircut");
        services.add("House Cleaning");
        services.add("Plumbing");
        services.add("Electrical Repair");
        services.add("Carpentry");

        System.out.println("===== AVAILABLE SERVICES =====");
        for (String service : services) {
            System.out.println(service);
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Which service do you want to update? ");
            String serviceToUpdate = scanner.nextLine().trim();

            System.out.print("Enter the new service name: ");
            String newServiceName = scanner.nextLine().trim();

            int serviceIndex = services.indexOf(serviceToUpdate);
            if (newServiceName.isEmpty()) {
                System.out.println("Service name cannot be empty.");
            } else if (serviceIndex != -1) {
                services.set(serviceIndex, newServiceName);
                System.out.println("Service updated successfully.");
            } else {
                System.out.println("Service not found.");
            }
        }

        System.out.println("===== UPDATED SERVICE CATALOGUE =====");
        for (String service : services) {
            System.out.println(service);
        }
    }
}