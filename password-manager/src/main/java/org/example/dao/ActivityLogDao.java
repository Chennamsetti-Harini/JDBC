package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActivityLogDao {

    private static final Logger logger = LogManager.getLogger(ActivityLogDao.class);

    public void log(int userId, String action, String description) {
        String sql = "INSERT INTO activity_logs (user_id, action, description) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, action);
            ps.setString(3, description);
            ps.executeUpdate();

            logger.info("Activity logged: userId=" + userId + ", action=" + action);

        } catch (Exception e) {
            logger.error("Failed to log activity", e);
        }
    }

    public List<String> getByUserId(int userId) {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM activity_logs WHERE user_id=? ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(
                        rs.getString("action") + " | " +
                                rs.getString("description") + " | " +
                                rs.getTimestamp("created_at")
                );
            }

            logger.info("Fetched " + list.size() + " activity logs for userId=" + userId);

        } catch (Exception e) {
            logger.error("Failed to fetch activity logs", e);
        }
        return list;
    }
}
