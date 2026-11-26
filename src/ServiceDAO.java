import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ServiceDAO {

    public boolean addService(
            int providerId,
            String serviceName,
            String category,
            String description,
            double price
    ) throws SQLException {

        if (serviceName == null || serviceName.trim().isEmpty()
                || category == null || category.trim().isEmpty()
                || !Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                "Invalid service information."
            );
        }

        String sql =
            "INSERT INTO services " +
            "(provider_id, service_name, category, description, price) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, providerId);
            statement.setString(2, serviceName.trim());
            statement.setString(3, category.trim());
            statement.setString(4, description);
            statement.setBigDecimal(
                5,
                java.math.BigDecimal.valueOf(price)
            );

            return statement.executeUpdate() == 1;
        }
    }

    public boolean updateService(
            int serviceId,
            String serviceName,
            String category,
            String description,
            double price
    ) throws SQLException {

        if (serviceName == null || serviceName.trim().isEmpty()
                || category == null || category.trim().isEmpty()
                || !Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                "Invalid service information."
            );
        }

        String sql =
            "UPDATE services " +
            "SET service_name = ?, category = ?, " +
            "description = ?, price = ? " +
            "WHERE service_id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, serviceName.trim());
            statement.setString(2, category.trim());
            statement.setString(3, description);
            statement.setBigDecimal(
                4,
                java.math.BigDecimal.valueOf(price)
            );
            statement.setInt(5, serviceId);

            return statement.executeUpdate() == 1;
        }
    }

    public boolean deactivateService(int serviceId)
            throws SQLException {

        String sql =
            "UPDATE services " +
            "SET is_available = FALSE " +
            "WHERE service_id = ? AND is_available = TRUE";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, serviceId);

            return statement.executeUpdate() == 1;
        }
    }

    public ArrayList<Service> getAllServices()
            throws SQLException {

        ArrayList<Service> services = new ArrayList<>();

        String sql =
            "SELECT s.service_id, s.provider_id, " +
            "s.service_name, u.full_name AS provider_name, " +
            "s.category, s.description, s.price, " +
            "s.is_available " +
            "FROM services s " +
            "JOIN users u ON s.provider_id = u.user_id " +
            "ORDER BY s.service_id";

        try (
            Connection connection =
                DatabaseConnection.getConnection();

            PreparedStatement statement =
                connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery()
        ) {

            while (result.next()) {

                Service service = new Service(
                    result.getInt("service_id"),
                    result.getInt("provider_id"),
                    result.getString("service_name"),
                    result.getString("provider_name"),
                    result.getString("category"),
                    result.getString("description"),
                    result.getDouble("price"),
                    result.getBoolean("is_available")
                );

                services.add(service);
            }
        }

        return services;
    }
}
