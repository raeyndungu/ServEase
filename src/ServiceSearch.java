import java.util.Locale;
import java.util.Scanner;

public class ServiceSearch {

    public static void main(String[] args) {
        String[] services = {
            "Haircut",
            "House Cleaning",
            "Plumbing",
            "Electrical Repair",
            "Carpentry"
        };

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a service to search for: ");
            String customerInput = scanner.nextLine();
            int matchCount = 0;
            String searchTerm = customerInput.trim().toLowerCase(Locale.ROOT);

            for (int i = 0; i < services.length; i++) {
                if (!searchTerm.isEmpty()
                        && services[i].toLowerCase(Locale.ROOT).contains(searchTerm)) {
                    System.out.println("Service found: " + services[i]);
                    matchCount++;
                }
            }

            if (matchCount == 0) {
                System.out.println("Sorry, no matching services were found.");
            }
            System.out.println("Total matching services: " + matchCount);
        }
    }
}