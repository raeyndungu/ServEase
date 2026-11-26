import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class ServiceManagerApp {

    public static void main(String[] args) {
        ArrayList<String> services = new ArrayList<>();
        services.add("Haircut");
        services.add("House Cleaning");
        services.add("Plumbing");
        services.add("Electrical Repair");
        services.add("Carpentry");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                displayMenu();
                System.out.print("Choose an option: ");

                if (!scanner.hasNextInt()) {
                    if (!scanner.hasNextLine()) {
                        break;
                    }
                    scanner.nextLine();
                    System.out.println("Please enter a number from 1 to 6.");
                    continue;
                }

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1:
                        displayServices(services);
                        break;
                    case 2:
                        addService(scanner, services);
                        break;
                    case 3:
                        removeService(scanner, services);
                        break;
                    case 4:
                        updateService(scanner, services);
                        break;
                    case 5:
                        searchServices(scanner, services);
                        break;
                    case 6:
                        System.out.println("Exiting ServEase Service Provider Management.");
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose an option from 1 to 6.");
                }
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\nSERVEASE");
        System.out.println("SERVICE PROVIDER MANAGEMENT");
        System.out.println("\nMAIN MENU");
        System.out.println("1. View Services       2. Add Service");
        System.out.println("3. Remove Service      4. Update Service");
        System.out.println("5. Search Service      6. Exit");
    }

    private static void displayServices(ArrayList<String> services) {
        System.out.println("===== SERVICE CATALOGUE =====");
        if (services.isEmpty()) {
            System.out.println("No services are available.");
        } else {
            for (int i = 0; i < services.size(); i++) {
                System.out.println((i + 1) + ". " + services.get(i));
            }
        }
        System.out.println("Total number of services: " + services.size());
    }

    private static void addService(Scanner scanner, ArrayList<String> services) {
        System.out.print("Enter a service name to add: ");
        String serviceName = scanner.nextLine().trim();

        if (serviceName.isEmpty()) {
            System.out.println("Service name cannot be empty.");
        } else if (findServiceIndex(services, serviceName) != -1) {
            System.out.println("This service already exists.");
        } else {
            services.add(serviceName);
            System.out.println("Service added successfully.");
        }
        displayServices(services);
    }

    private static void removeService(Scanner scanner, ArrayList<String> services) {
        System.out.print("Enter a service name to remove: ");
        String serviceName = scanner.nextLine().trim();

        if (serviceName.isEmpty()) {
            System.out.println("Please enter a service name.");
        } else {
            int serviceIndex = findServiceIndex(services, serviceName);
            if (serviceIndex == -1) {
                System.out.println("Service not found.");
            } else {
                services.remove(serviceIndex);
                System.out.println("Service removed successfully.");
            }
        }
        displayServices(services);
    }

    private static void updateService(Scanner scanner, ArrayList<String> services) {
        System.out.print("Enter the service name to update: ");
        String oldServiceName = scanner.nextLine().trim();

        if (oldServiceName.isEmpty()) {
            System.out.println("Please enter a service name.");
            displayServices(services);
            return;
        }

        int serviceIndex = findServiceIndex(services, oldServiceName);

        if (serviceIndex == -1) {
            System.out.println("Service not found.");
            displayServices(services);
            return;
        }

        System.out.print("Enter the new service name: ");
        String newServiceName = scanner.nextLine().trim();

        if (newServiceName.isEmpty()) {
            System.out.println("Service name cannot be empty.");
        } else {
            int duplicateIndex = findServiceIndex(services, newServiceName);
            if (duplicateIndex != -1 && duplicateIndex != serviceIndex) {
                System.out.println("This service already exists.");
            } else {
                services.set(serviceIndex, newServiceName);
                System.out.println("Service updated successfully.");
            }
        }
        displayServices(services);
    }

    private static void searchServices(Scanner scanner, ArrayList<String> services) {
        System.out.print("Enter a service name to search for: ");
        String searchTerm = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        if (searchTerm.isEmpty()) {
            System.out.println("Please enter a search term.");
            return;
        }

        int matchCount = 0;

        for (String service : services) {
            if (service.toLowerCase(Locale.ROOT).contains(searchTerm)) {
                System.out.println("Service found: " + service);
                matchCount++;
            }
        }

        if (matchCount == 0) {
            System.out.println("No matching services were found.");
        }
    }

    private static int findServiceIndex(ArrayList<String> services, String serviceName) {
        for (int i = 0; i < services.size(); i++) {
            if (services.get(i).equalsIgnoreCase(serviceName)) {
                return i;
            }
        }
        return -1;
    }
}