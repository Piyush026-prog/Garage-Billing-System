package services;

import config.DbConfig;
import entity.Invoice;
import entity.InvoiceDetail;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InvoiceService {
    public int insertInvoice(Connection conn, int customerId, int vehicleId) throws SQLException {
        String sql = "INSERT INTO invoices (customer_id, vehicle_id) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, customerId);
            ps.setInt(2, vehicleId);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
                throw new SQLException("Invoice ID could not be retrieved.");
            }
        }
    }

    public void insertInvoiceDetail(Connection conn, int invoiceId, int serviceId,
                                    int quantity, java.math.BigDecimal unitPrice) throws SQLException {
        String sql = "INSERT INTO invoice_details "
                + "(invoice_id, service_id, quantity, unit_price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, invoiceId);
            ps.setInt(2, serviceId);
            ps.setInt(3, quantity);
            ps.setBigDecimal(4, unitPrice);
            ps.executeUpdate();
        }
    }

    public List<Invoice> getAllInvoices() throws SQLException {
        Map<Integer, Invoice> invoiceMap = new LinkedHashMap<>();
        String sql = "SELECT i.id AS invoice_id, i.customer_id, i.vehicle_id, i.invoice_date, "
                + "d.service_id, d.quantity, d.unit_price, s.description "
                + "FROM invoices i "
                + "LEFT JOIN invoice_details d ON i.id = d.invoice_id "
                + "LEFT JOIN services s ON d.service_id = s.id "
                + "ORDER BY i.id, d.id";

        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int invoiceId = rs.getInt("invoice_id");
                Invoice invoice = invoiceMap.get(invoiceId);
                if (invoice == null) {
                    invoice = new Invoice(invoiceId, rs.getInt("customer_id"),
                            rs.getInt("vehicle_id"), rs.getTimestamp("invoice_date"));
                    invoiceMap.put(invoiceId, invoice);
                }

                int serviceId = rs.getInt("service_id");
                if (!rs.wasNull()) {
                    invoice.addDetail(new InvoiceDetail(serviceId, rs.getString("description"),
                            rs.getInt("quantity"), rs.getBigDecimal("unit_price")));
                }
            }
        }
        return new ArrayList<>(invoiceMap.values());
    }
}
