package com.carrental.test;

import com.carrental.dao.VehicleDAO;
import com.carrental.model.Vehicle;
import com.carrental.util.DBConnection;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.sql.Connection;

public class VehicleDAOTest {
    private VehicleDAO vehicleDAO;
    private Connection conn;

    @Before
    public void setUp() throws Exception {
        conn = DBConnection.getConnection();
        vehicleDAO = new VehicleDAO();
    }

    @After
    public void tearDown() throws Exception {
        if (conn != null) conn.close();
    }

    @Test
    public void testAddVehicle() throws Exception {
        Vehicle vehicle = new Vehicle();
        vehicle.setModel("Hyundai");
        vehicle.setType("Sedan");
        vehicle.setStatus("Available");
        vehicle.setPrice(400);
        vehicle.setBranchId(1);
        vehicle.setBookingCount(0);

        boolean isAdded = vehicleDAO.addVehicle(vehicle);
        Assert.assertTrue("Vehicle should be added successfully", isAdded);
    }

    @Test
    public void testGetAllVehicles() throws Exception {
        Assert.assertNotNull("Vehicle list should not be null", vehicleDAO.getAllVehicles());
    }
}
