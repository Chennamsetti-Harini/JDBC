package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoginHistoryDao {

    private static final Logger logger = LogManager.getLogger(LoginHistoryDao.class);

    public void log(int userId, String status, String ip) {
        String sql = "INSERT INTO login_history (user_id, login_status, ip_address) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, status);
            ps.setString(3, ip);
            ps.executeUpdate();

            logger.info("Login history saved: userId=" + userId + ", status=" + status);

        } catch (Exception e) {
            logger.error("Failed to log login history", e);
        }
    }

    public List<String> getByUserId(int userId) {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM login_history WHERE user_id=? ORDER BY login_time DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(
                        rs.getString("login_status") + " | " +
                                rs.getTimestamp("login_time") + " | " +
                                rs.getString("ip_address")
                );
            }

            logger.info("Fetched " + list.size() + " login records for userId=" + userId);

        } catch (Exception e) {
            logger.error("Failed to fetch login history", e);
        }
        return list;
    }
}
