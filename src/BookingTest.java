import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class BookingTest {

    public static void main(String[] args) {

        BookingDAO bookingDAO = new BookingDAO();

        // Verify these IDs in MySQL Workbench.
        int customerId = 2;
        int serviceId = 1;

        // Schedule the appointment for tomorrow at 10 AM.
        LocalDateTime appointmentDate =
                LocalDateTime.now()
                        .plusDays(1)
                        .withHour(10)
                        .withMinute(0)
                        .withSecond(0)
                        .withNano(0);

        try {

            System.out.println("===== SERVEASE BOOKING =====");

            int bookingId = bookingDAO.createBooking(
                    customerId,
                    serviceId,
                    appointmentDate
            );

            if (bookingId == -1) {

                System.out.println(
                        "Booking failed. Check the customer and service IDs."
                );

                return;
            }

            System.out.println(
                    "Booking created successfully!"
            );

            System.out.println("Booking ID: " + bookingId);

            System.out.println("\n===== CUSTOMER BOOKINGS =====");

            ArrayList<Booking> bookings =
                    bookingDAO.getBookingsByCustomer(customerId);

            for (Booking booking : bookings) {

                booking.displayDetails();

                System.out.println("-------------------------");
            }

            System.out.println(
                    "Total bookings: " + bookings.size()
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Validation error: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}