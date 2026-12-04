package services;

import config.DbConfig;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class BillingService {
    private final CustomerServices customerServices = new CustomerServices();
    private final VehicleService vehicleService = new VehicleService();
    private final ServiceCatalogService catalogService = new ServiceCatalogService();
    private final InvoiceService invoiceService = new InvoiceService();

    public int createInvoice(int customerId, int vehicleId,
                             List<Integer> serviceIds, List<Integer> quantities) throws SQLException {
        if (serviceIds == null || quantities == null || serviceIds.isEmpty()
                || serviceIds.size() != quantities.size()) {
            throw new IllegalArgumentException("Select at least one service and provide a quantity for each.");
        }

        try (Connection conn = DbConfig.getConnection()) {
            conn.setAutoCommit(false);
            try {
                if (!customerServices.customerExists(conn, customerId)) {
                    throw new IllegalArgumentException("Customer ID " + customerId + " does not exist.");
                }
                if (!vehicleService.vehicleBelongsToCustomer(conn, vehicleId, customerId)) {
                    throw new IllegalArgumentException(
                            "Vehicle ID " + vehicleId + " does not belong to customer ID " + customerId + ".");
                }

                for (int i = 0; i < serviceIds.size(); i++) {
                    if (quantities.get(i) == null || quantities.get(i) <= 0) {
                        throw new IllegalArgumentException("Every service quantity must be greater than zero.");
                    }
                    if (!catalogService.serviceExists(conn, serviceIds.get(i))) {
                        throw new IllegalArgumentException("Service ID " + serviceIds.get(i) + " does not exist.");
                    }
                }

                int invoiceId = invoiceService.insertInvoice(conn, customerId, vehicleId);
                for (int i = 0; i < serviceIds.size(); i++) {
                    int serviceId = serviceIds.get(i);
                    int quantity = quantities.get(i);
                    BigDecimal currentPrice = catalogService.getCurrentCost(conn, serviceId);
                    invoiceService.insertInvoiceDetail(conn, invoiceId, serviceId, quantity, currentPrice);
                }

                conn.commit();
                return invoiceId;
            } catch (Exception e) {
                conn.rollback();
                if (e instanceof SQLException) throw (SQLException) e;
                if (e instanceof IllegalArgumentException) throw (IllegalArgumentException) e;
                throw new SQLException("Invoice creation failed.", e);
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
