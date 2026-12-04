package services;

import config.DbConfig;
import entity.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceCatalogService {
    public List<Service> getAllServices() throws SQLException {
        List<Service> services = new ArrayList<>();
        String sql = "SELECT id, description, cost FROM services ORDER BY id";
        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                services.add(new Service(rs.getInt("id"), rs.getString("description"),
                        rs.getBigDecimal("cost")));
            }
        }
        return services;
    }

    public boolean serviceExists(Connection conn, int serviceId) throws SQLException {
        String sql = "SELECT 1 FROM services WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public java.math.BigDecimal getCurrentCost(Connection conn, int serviceId) throws SQLException {
        String sql = "SELECT cost FROM services WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getBigDecimal("cost");
                throw new SQLException("Service ID " + serviceId + " does not exist.");
            }
        }
    }
}
