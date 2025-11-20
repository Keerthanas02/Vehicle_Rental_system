package com.carrental.dao;

import com.carrental.model.Branch;
import com.carrental.util.DBConnection;
import com.carrental.util.LoggerUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class BranchDAO {
    private static final Logger logger = LoggerUtil.getLogger();

    public boolean insertBranch(Branch b) {
        String q = "INSERT INTO branches(name, location) VALUES(?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.getName());
            ps.setString(2, b.getLocation());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) b.setId(rs.getInt(1));
                }
                logger.info("Branch added: " + b.getName());
                return true;
            }
        } catch (Exception e) {
            logger.severe("Error adding branch: " + e.getMessage());
        }
        return false;
    }

    public List<Branch> getAllBranches() {
        List<Branch> list = new ArrayList<>();
        String q = "SELECT * FROM branches";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(q)) {
            while (rs.next()) {
                Branch b = new Branch();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setLocation(rs.getString("location"));
                list.add(b);
            }
        } catch (Exception e) {
            logger.severe("Error fetching branches: " + e.getMessage());
        }
        return list;
    }
}
