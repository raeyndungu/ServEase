
public class ServiceProvider extends User {

    private String businessName = "Not specified";

    public ServiceProvider(String name, String phoneNumber, String email) {
        super(name, phoneNumber, email);
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        if (businessName != null && !businessName.trim().isEmpty()) {
            this.businessName = businessName;
        }
    }

    public void displayBusinessDetails() {
        System.out.println("Business Name: " + getBusinessName());
    }

    public void provideService() {
        System.out.println(getName() + " is providing a service...");
    }

    @Override
    public void displayDetails() {

        System.out.println("===== SERVICE PROVIDER =====");

        super.displayDetails();

        displayBusinessDetails();

        System.out.println("Account Type: Service Provider");
    }

    @Override
    public void showDashboard() {
        System.out.println("\n===== SERVICE PROVIDER DASHBOARD =====");
        System.out.println("1. View My Services");
        System.out.println("2. Add Service");
        System.out.println("3. Update Service");
        System.out.println("4. Deactivate Service");
        System.out.println("0. Return");
    }
}