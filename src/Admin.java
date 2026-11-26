
public class Admin extends User {

    public Admin(String name, String phoneNumber, String email) {
        super(name, phoneNumber, email);
    }

    @Override
    public void showDashboard() {
        System.out.println("\n===== ADMIN DASHBOARD =====");
        System.out.println("1. View All Services");
        System.out.println("2. Generate System Report");
        System.out.println("0. Return");
    }

    public void manageUsers() {
        System.out.println("Administrator is managing users...");
    }

    public void generateReport() {
        System.out.println("Administrator is generating a system report...");
    }
}
