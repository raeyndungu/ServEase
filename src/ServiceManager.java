import java.util.ArrayList;

public class ServiceManager {

    public static void main(String[] args) {
        ArrayList<String> services = new ArrayList<>();

        services.add("Haircut");
        services.add("House Cleaning");
        services.add("Plumbing");
        services.add("Electrical Repair");
        services.add("Carpentry");

        services.add("Painting");

        System.out.println("===== SERVEASE SERVICES =====");
        for (String service : services) {
            System.out.println(service);
        }

        System.out.println("Total number of services: " + services.size());
    }
}