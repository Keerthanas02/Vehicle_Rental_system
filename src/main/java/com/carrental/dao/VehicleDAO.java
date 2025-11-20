package com.carrental.dao;

import com.carrental.model.Vehicle;
import com.carrental.util.DBConnection;
import com.carrental.util.LoggerUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class VehicleDAO {
    private static final Logger logger = LoggerUtil.getLogger();

    public boolean insertVehicle(Vehicle v) {
        String q = "INSERT INTO vehicles(model, type, price, status, branch_id, booking_count) VALUES(?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, v.getModel());
            ps.setString(2, v.getType());
            ps.setDouble(3, v.getPrice());
            ps.setString(4, v.getStatus());
            ps.setInt(5, v.getBranchId());
            ps.setInt(6, v.getBookingCount());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) v.setId(rs.getInt(1));
                }
                logger.info("Vehicle added: " + v.getModel());
                return true;
            }
        } catch (Exception e) {
            logger.severe("Error adding vehicle: " + e.getMessage());
        }
        return false;
    }

    public List<Vehicle> getVehiclesByBranch(int branchId) {
        List<Vehicle> list = new ArrayList<>();
        String q = "SELECT * FROM vehicles WHERE branch_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {
            ps.setInt(1, branchId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vehicle v = new Vehicle();
                    v.setId(rs.getInt("id"));
                    v.setModel(rs.getString("model"));
                    v.setType(rs.getString("type"));
                    v.setPrice(rs.getDouble("price"));
                    v.setStatus(rs.getString("status"));
                    v.setBranchId(rs.getInt("branch_id"));
                    v.setBookingCount(rs.getInt("booking_count"));
                    list.add(v);
                }
            }
        } catch (Exception e) {
            logger.severe("Error fetching vehicles: " + e.getMessage());
        }
        return list;
    }

    // For selection across branches
    public List<Vehicle> getAllAvailableVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String q = "SELECT * FROM vehicles WHERE status = 'Available'";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(q)) {
            while (rs.next()) {
                Vehicle v = new Vehicle();
                v.setId(rs.getInt("id"));
                v.setModel(rs.getString("model"));
                v.setType(rs.getString("type"));
                v.setPrice(rs.getDouble("price"));
                v.setStatus(rs.getString("status"));
                v.setBranchId(rs.getInt("branch_id"));
                v.setBookingCount(rs.getInt("booking_count"));
                list.add(v);
            }
        } catch (Exception e) {
            logger.severe("Error fetching available vehicles: " + e.getMessage());
        }
        return list;
    }

    public synchronized boolean rentVehicleTransactional(int carId) {
        String qCheck = "SELECT status FROM vehicles WHERE id = ? FOR UPDATE";
        String qUpdate = "UPDATE vehicles SET status = 'Rented', booking_count = booking_count + 1 WHERE id = ?";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(qCheck)) {
                ps.setInt(1, carId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String status = rs.getString("status");
                        if (!"Available".equalsIgnoreCase(status)) {
                            c.rollback();
                            return false;
                        }
                    } else {
                        c.rollback();
                        return false;
                    }
                }
            }
            try (PreparedStatement ps2 = c.prepareStatement(qUpdate)) {
                ps2.setInt(1, carId);
                ps2.executeUpdate();
            }
            c.commit();
            logger.info("Vehicle rented (transactional): " + carId);
            return true;
        } catch (Exception e) {
            logger.severe("Error renting vehicle: " + e.getMessage());
            return false;
        }
    }

    public boolean addVehicle(Vehicle vehicle) {
        return insertVehicle(vehicle) ;
    }

    public Object getAllVehicles() {
        return getAllAvailableVehicles();
    }
}
