public class BookingCancellationTest {

    public static void main(String[] args) {

        BookingDAO bookingDAO = new BookingDAO();

        int bookingId = 1;
        int customerId = 2;

        try {

            boolean cancelled = bookingDAO.cancelBooking(
                bookingId,
                customerId
            );

            if (cancelled) {
                System.out.println("Booking cancelled successfully!");
            } else {
                System.out.println("Booking could not be cancelled.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}