import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final int PROVIDER_ID = 1;
    private static final int CUSTOMER_ID = 2;

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {

        Customer customer = new Customer(
            "Demo Customer",
            "0700112233",
            "customer@example.test"
        );

        ServiceProvider provider = new ServiceProvider(
            "Brian Otieno",
            "0711223344",
            "brian@example.test"
        );

        provider.setBusinessName("Brian's Barbershop");

        Admin admin = new Admin(
            "System Administrator",
            "0700223344",
            "admin@example.test"
        );

        // Runtime polymorphism
        User[] users = {customer, provider, admin};

        ServiceDAO serviceDAO = new ServiceDAO();
        BookingDAO bookingDAO = new BookingDAO();

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                System.out.println("\n================================");
                System.out.println("          SERVEASE");
                System.out.println("   SERVICE BOOKING PLATFORM");
                System.out.println("================================");
                System.out.println("1. Customer");
                System.out.println("2. Service Provider");
                System.out.println("3. Administrator");
                System.out.println("0. Exit");

                int choice = readInt(scanner, "Select your role: ");

                try {

                    switch (choice) {

                        case 1:
                            users[0].displayDetails();
                            customerMenu(
                                scanner, customer,
                                serviceDAO, bookingDAO
                            );
                            break;

                        case 2:
                            users[1].displayDetails();
                            providerMenu(
                                scanner, provider, serviceDAO
                            );
                            break;

                        case 3:
                            users[2].displayDetails();
                            adminMenu(
                                scanner, admin, serviceDAO
                            );
                            break;

                        case 0:
                            running = false;
                            System.out.println(
                                "Thank you for using ServEase!"
                            );
                            break;

                        default:
                            System.out.println("Invalid option.");
                    }

                } catch (SQLException e) {
                    System.out.println(
                        "Database error: " + e.getMessage()
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Application error: " + e.getMessage());
        }
    }

    // ================= CUSTOMER MENU =================

    private static void customerMenu(
            Scanner scanner,
            Customer customer,
            ServiceDAO serviceDAO,
            BookingDAO bookingDAO
    ) throws SQLException {

        while (true) {

            customer.showDashboard();

            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {

                case 1:
                    displayAvailableServices(serviceDAO);
                    break;

                case 2:
                    searchServices(scanner, serviceDAO);
                    break;

                case 3:
                    bookService(scanner, serviceDAO, bookingDAO);
                    break;

                case 4:
                    viewCustomerBookings(bookingDAO);
                    break;

                case 5:
                    cancelCustomerBooking(scanner, bookingDAO);
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ================= SERVICE BROWSING =================

    private static void displayAvailableServices(
            ServiceDAO serviceDAO
    ) throws SQLException {

        ArrayList<Service> services = serviceDAO.getAllServices();

        System.out.println("\n===== AVAILABLE SERVICES =====");

        int count = 0;

        for (Service service : services) {

            if (service.isAvailable()) {

                System.out.println("\nService ID: " +
                        service.getServiceId());

                service.displayDetails();

                System.out.println("----------------------");
                count++;
            }
        }

        System.out.println("Total available services: " + count);
    }

    private static void searchServices(
            Scanner scanner,
            ServiceDAO serviceDAO
    ) throws SQLException {

        String searchTerm = readText(
            scanner, "Enter service name or category: "
        ).toLowerCase(Locale.ROOT);

        if (searchTerm.isEmpty()) {
            System.out.println("Please enter a search term.");
            return;
        }

        ArrayList<Service> services = serviceDAO.getAllServices();

        int matches = 0;

        for (Service service : services) {

            boolean nameMatches =
                service.getServiceName()
                    .toLowerCase(Locale.ROOT)
                    .contains(searchTerm);

            boolean categoryMatches =
                service.getCategory()
                    .toLowerCase(Locale.ROOT)
                    .contains(searchTerm);

            if (service.isAvailable()
                    && (nameMatches || categoryMatches)) {

                System.out.println("\nService ID: " +
                        service.getServiceId());

                service.displayDetails();

                System.out.println("----------------------");
                matches++;
            }
        }

        System.out.println("Total matching services: " + matches);
    }

    // ================= CUSTOMER BOOKING =================

    private static void bookService(
            Scanner scanner,
            ServiceDAO serviceDAO,
            BookingDAO bookingDAO
    ) throws SQLException {

        displayAvailableServices(serviceDAO);

        int serviceId = readInt(
            scanner, "\nEnter the Service ID to book: "
        );

        LocalDateTime appointmentDate = readAppointmentDate(scanner);

        int bookingId = bookingDAO.createBooking(
            CUSTOMER_ID,
            serviceId,
            appointmentDate
        );

        if (bookingId != -1) {
            System.out.println(
                "\nBooking created successfully!"
            );
            System.out.println("Your Booking ID is: " + bookingId);
        } else {
            System.out.println(
                "Booking failed. Please verify the service ID."
            );
        }
    }

    private static void viewCustomerBookings(
            BookingDAO bookingDAO
    ) throws SQLException {

        ArrayList<Booking> bookings =
            bookingDAO.getBookingsByCustomer(CUSTOMER_ID);

        System.out.println("\n===== MY BOOKINGS =====");

        if (bookings.isEmpty()) {
            System.out.println("You have no bookings.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayDetails();
            System.out.println("----------------------");
        }
    }

    private static void cancelCustomerBooking(
            Scanner scanner,
            BookingDAO bookingDAO
    ) throws SQLException {

        viewCustomerBookings(bookingDAO);

        int bookingId = readInt(
            scanner, "\nEnter Booking ID to cancel: "
        );

        boolean cancelled = bookingDAO.cancelBooking(
            bookingId, CUSTOMER_ID
        );

        if (cancelled) {
            System.out.println("Booking cancelled successfully.");
        } else {
            System.out.println(
                "Booking could not be cancelled."
            );
        }
    }

    // ================= PROVIDER MENU =================

    private static void providerMenu(
            Scanner scanner,
            ServiceProvider provider,
            ServiceDAO serviceDAO
    ) throws SQLException {

        while (true) {

            provider.showDashboard();

            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {

                case 1:
                    displayProviderServices(serviceDAO);
                    break;

                case 2:
                    addProviderService(scanner, serviceDAO);
                    break;

                case 3:
                    updateProviderService(scanner, serviceDAO);
                    break;

                case 4:
                    deactivateProviderService(scanner, serviceDAO);
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void displayProviderServices(
            ServiceDAO serviceDAO
    ) throws SQLException {

        ArrayList<Service> services = serviceDAO.getAllServices();

        System.out.println("\n===== MY BUSINESS SERVICES =====");

        int count = 0;

        for (Service service : services) {

            if (service.getProviderId() == PROVIDER_ID) {

                System.out.println("\nService ID: " +
                        service.getServiceId());

                service.displayDetails();

                System.out.println("----------------------");
                count++;
            }
        }

        System.out.println("Total services: " + count);
    }

    private static void addProviderService(
            Scanner scanner,
            ServiceDAO serviceDAO
    ) throws SQLException {

        System.out.println("\n===== ADD NEW SERVICE =====");

        String name = readText(scanner, "Service name: ");
        String category = readText(scanner, "Category: ");
        String description = readText(scanner, "Description: ");
        double price = readPrice(scanner);

        if (name.isEmpty() || category.isEmpty()) {
            System.out.println(
                "Service name and category are required."
            );
            return;
        }

        boolean added = serviceDAO.addService(
            PROVIDER_ID, name, category, description, price
        );

        System.out.println(
            added ? "Service added successfully."
                  : "Service could not be added."
        );
    }

    private static void updateProviderService(
            Scanner scanner,
            ServiceDAO serviceDAO
    ) throws SQLException {

        displayProviderServices(serviceDAO);

        int serviceId = readInt(
            scanner, "\nEnter Service ID to update: "
        );

        if (!providerOwnsService(serviceDAO, serviceId)) {
            System.out.println("Service not found in your business.");
            return;
        }

        String name = readText(scanner, "New service name: ");
        String category = readText(scanner, "New category: ");
        String description = readText(scanner, "New description: ");
        double price = readPrice(scanner);

        boolean updated = serviceDAO.updateService(
            serviceId, name, category, description, price
        );

        System.out.println(
            updated ? "Service updated successfully."
                    : "Service could not be updated."
        );
    }

    private static void deactivateProviderService(
            Scanner scanner,
            ServiceDAO serviceDAO
    ) throws SQLException {

        displayProviderServices(serviceDAO);

        int serviceId = readInt(
            scanner, "\nEnter Service ID to deactivate: "
        );

        if (!providerOwnsService(serviceDAO, serviceId)) {
            System.out.println("Service not found in your business.");
            return;
        }

        boolean deactivated =
            serviceDAO.deactivateService(serviceId);

        System.out.println(
            deactivated ? "Service deactivated successfully."
                        : "Service could not be deactivated."
        );
    }

    private static boolean providerOwnsService(
            ServiceDAO serviceDAO,
            int serviceId
    ) throws SQLException {

        for (Service service : serviceDAO.getAllServices()) {

            if (service.getServiceId() == serviceId
                    && service.getProviderId() == PROVIDER_ID) {
                return true;
            }
        }

        return false;
    }

    // ================= ADMIN MENU =================

    private static void adminMenu(
            Scanner scanner,
            Admin admin,
            ServiceDAO serviceDAO
    ) throws SQLException {

        while (true) {

            admin.showDashboard();

            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {

                case 1:
                    ArrayList<Service> services =
                        serviceDAO.getAllServices();

                    for (Service service : services) {
                        System.out.println("\nService ID: " +
                                service.getServiceId());

                        service.displayDetails();
                    }
                    break;

                case 2:
                    admin.generateReport();

                    ArrayList<Service> allServices =
                        serviceDAO.getAllServices();

                    int available = 0;

                    for (Service service : allServices) {
                        if (service.isAvailable()) {
                            available++;
                        }
                    }

                    System.out.println(
                        "Total services: " + allServices.size()
                    );

                    System.out.println(
                        "Available services: " + available
                    );
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ================= INPUT HELPERS =================

    private static int readInt(
            Scanner scanner,
            String prompt
    ) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(
            Scanner scanner,
            String prompt
    ) {

        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static double readPrice(Scanner scanner) {

        while (true) {

            System.out.print("Price in KSh: ");

            try {

                double price = Double.parseDouble(
                    scanner.nextLine().trim()
                );

                if (price > 0 && Double.isFinite(price)) {
                    return price;
                }

                System.out.println("Price must be greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price.");
            }
        }
    }

    private static LocalDateTime readAppointmentDate(
            Scanner scanner
    ) {

        while (true) {

            System.out.print(
                "Appointment date and time (yyyy-MM-dd HH:mm): "
            );

            String input = scanner.nextLine().trim();

            try {

                LocalDateTime date =
                    LocalDateTime.parse(input, DATE_FORMAT);

                if (date.isAfter(LocalDateTime.now())) {
                    return date;
                }

                System.out.println(
                    "Please choose a future appointment."
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Invalid date format. Example: 2026-11-27 10:00"
                );
            }
        }
    }
}