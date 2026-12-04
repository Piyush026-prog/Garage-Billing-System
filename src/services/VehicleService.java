package services;

import config.DbConfig;
import entity.Vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleService {
    public int addVehicle(Vehicle vehicle) throws SQLException {
        String sql = "INSERT INTO vehicles (customer_id, number_plate, model) VALUES (?, ?, ?)";
        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, vehicle.getCustomerId());
            ps.setString(2, vehicle.getNumberPlate());
            ps.setString(3, vehicle.getModel());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
                throw new SQLException("Vehicle was saved but its ID could not be retrieved.");
            }
        }
    }

    public List<Vehicle> getAllVehicles() throws SQLException {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT id, customer_id, number_plate, model FROM vehicles ORDER BY id";
        try (Connection conn = DbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                vehicles.add(new Vehicle(rs.getInt("id"), rs.getInt("customer_id"),
                        rs.getString("number_plate"), rs.getString("model")));
            }
        }
        return vehicles;
    }

    public boolean vehicleBelongsToCustomer(Connection conn, int vehicleId,
                                             int customerId) throws SQLException {
        String sql = "SELECT 1 FROM vehicles WHERE id = ? AND customer_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vehicleId);
            ps.setInt(2, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
