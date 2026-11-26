import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class BookingDAO {

    // CREATE: Book a service
    public int createBooking(
            int customerId,
            int serviceId,
            LocalDateTime appointmentDateTime
    ) throws SQLException {

        if (appointmentDateTime == null ||
                !appointmentDateTime.isAfter(LocalDateTime.now())) {

            throw new IllegalArgumentException(
                    "Appointment must be in the future."
            );
        }

        String sql = """
            INSERT INTO bookings
            (customer_id, service_id, appointment_datetime)

            SELECT u.user_id, s.service_id, ?

            FROM users u

            JOIN services s
                ON s.service_id = ?

            WHERE u.user_id = ?
              AND u.role = 'CUSTOMER'
              AND s.is_available = TRUE
            """;

        try (
            Connection connection =
                    DatabaseConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(
                            sql,
                            PreparedStatement.RETURN_GENERATED_KEYS
                    )
        ) {

            statement.setTimestamp(
                    1, Timestamp.valueOf(appointmentDateTime)
            );

            statement.setInt(2, serviceId);
            statement.setInt(3, customerId);

            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {
                return -1;
            }

            try (ResultSet keys = statement.getGeneratedKeys()) {

                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        return -1;
    }

    // READ: Get all bookings belonging to a customer
    public ArrayList<Booking> getBookingsByCustomer(
            int customerId
    ) throws SQLException {

        ArrayList<Booking> bookings = new ArrayList<>();

        String sql = """
            SELECT
                b.booking_id,
                s.service_name,
                provider.full_name AS provider_name,
                b.appointment_datetime,
                b.status,
                s.price

            FROM bookings b

            JOIN services s
                ON b.service_id = s.service_id

            JOIN users provider
                ON s.provider_id = provider.user_id

            WHERE b.customer_id = ?

            ORDER BY b.appointment_datetime
            """;

        try (
            Connection connection =
                    DatabaseConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, customerId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Booking booking = new Booking(
                            result.getInt("booking_id"),
                            result.getString("service_name"),
                            result.getString("provider_name"),
                            result.getTimestamp(
                                    "appointment_datetime"
                            ).toLocalDateTime(),
                            result.getString("status"),
                            result.getBigDecimal("price")
                    );

                    bookings.add(booking);
                }
            }
        }

        return bookings;
    }

    // UPDATE: Cancel a customer's booking
    public boolean cancelBooking(
            int bookingId,
            int customerId
    ) throws SQLException {

        String sql = """
            UPDATE bookings

            SET status = 'CANCELLED'

            WHERE booking_id = ?
              AND customer_id = ?
              AND status IN ('PENDING', 'CONFIRMED')
            """;

        try (
            Connection connection =
                    DatabaseConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, bookingId);
            statement.setInt(2, customerId);

            return statement.executeUpdate() == 1;
        }
    }
}