public class ServiceCatalogue {

    public static void main(String[] args) {
        String[] services = {
            "Haircut",
            "House Cleaning",
            "Plumbing",
            "Electrical Repair",
            "Carpentry"
        };

        System.out.println("===== SERVEASE SERVICES =====");
        for (int i = 0; i < services.length; i++) {
            System.out.println((i + 1) + ". " + services[i]);
        }

        System.out.println("\nTotal Available Services: " + services.length);
    }
}