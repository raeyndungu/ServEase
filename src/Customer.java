
public class Customer extends User {

    // Constructor
    public Customer(String name, String phoneNumber, String email) {

        // Call parent constructor
        super(name, phoneNumber, email);
    }

    // Customer-specific method
    public void bookService() {
        System.out.println(getName() + " is booking a service...");
    }

    public void bookService(String serviceName) {
        System.out.println(getName() + " booked " + serviceName);
    }

    public void bookService(String serviceName, String date) {
        System.out.println(getName() + " booked " + serviceName + " for " + date);
    }

    // Method overriding
    @Override
    public void displayDetails() {
        System.out.println("===== CUSTOMER DETAILS =====");
        super.displayDetails();
        System.out.println("Account Type: Customer");
    }

    @Override
    public void showDashboard() {
        System.out.println("\n===== CUSTOMER DASHBOARD =====");
        System.out.println("1. Browse Services");
        System.out.println("2. Search Services");
        System.out.println("3. Book a Service");
        System.out.println("4. View My Bookings");
        System.out.println("5. Cancel Booking");
        System.out.println("0. Return");
    }
}