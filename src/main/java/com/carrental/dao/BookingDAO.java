package com.carrental.dao;

import com.carrental.model.Booking;
import com.carrental.util.DBConnection;
import com.carrental.util.LoggerUtil;

import java.sql.*;
import java.util.logging.Logger;

public class BookingDAO {
    private static final Logger logger = LoggerUtil.getLogger();

    public boolean insertBooking(Booking b) {
        String q = "INSERT INTO booking(car_id, customer_name, start_date, end_date, total_amount) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, b.getCarId());
            ps.setString(2, b.getCustomerName());
            ps.setDate(3, Date.valueOf(b.getStartDate()));
            ps.setDate(4, Date.valueOf(b.getEndDate()));
            ps.setDouble(5, b.getTotalAmount());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                logger.info("Booking inserted for car: " + b.getCarId());
                return true;
            }
        } catch (Exception e) {
            logger.severe("Error inserting booking: " + e.getMessage());
        }
        return false;
    }
}
