import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {

    private int bookingId;
    private String serviceName;
    private String providerName;
    private LocalDateTime appointmentDateTime;
    private String status;
    private BigDecimal price;

    public Booking(
            int bookingId,
            String serviceName,
            String providerName,
            LocalDateTime appointmentDateTime,
            String status,
            BigDecimal price) {

        this.bookingId = bookingId;
        this.serviceName = serviceName;
        this.providerName = providerName;
        this.appointmentDateTime = appointmentDateTime;
        this.status = status;
        this.price = price;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getProviderName() {
        return providerName;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void displayDetails() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");

        System.out.println("Booking ID: " + bookingId);
        System.out.println("Service: " + serviceName);
        System.out.println("Provider: " + providerName);
        System.out.println(
                "Appointment: " + appointmentDateTime.format(formatter)
        );
        System.out.println("Price: KSh " + price);
        System.out.println("Status: " + status);
    }
}