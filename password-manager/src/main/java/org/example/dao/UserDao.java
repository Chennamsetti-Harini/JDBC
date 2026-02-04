package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;
import org.example.model.User;

import java.sql.*;

public class UserDao {

    private static final Logger logger = LogManager.getLogger(UserDao.class);

    public int createUser(User user) {
        String sql = "INSERT INTO users (name, email, master_password) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getMasterPassword());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                logger.info("User created: id=" + id + ", email=" + user.getEmail());
                return id;
            }

        } catch (Exception e) {
            logger.error("Failed to create user: " + user.getEmail(), e);
        }
        return -1;
    }

    public User findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setMasterPassword(rs.getString("master_password"));
                return u;
            }

        } catch (Exception e) {
            logger.error("Failed to find user by email: " + email, e);
        }
        return null;
    }

    public boolean updateUser(User user) {
        String sql = "UPDATE users SET name=?, email=? WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setInt(3, user.getUserId());

            boolean success = ps.executeUpdate() > 0;
            if (success)
                logger.info("User profile updated: id=" + user.getUserId());
            return success;

        } catch (Exception e) {
            logger.error("Failed to update user profile: id=" + user.getUserId(), e);
        }
        return false;
    }

    public boolean updatePassword(int userId, String newPassword) {
        String sql = "UPDATE users SET master_password=? WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setInt(2, userId);

            boolean success = ps.executeUpdate() > 0;
            if (success)
                logger.info("Master password updated for userId=" + userId);
            return success;

        } catch (Exception e) {
            logger.error("Failed to update password for userId=" + userId, e);
        }
        return false;
    }
    public User findById(int userId) {
        String sql = "SELECT * FROM users WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setMasterPassword(rs.getString("master_password"));
                return u;
            }

        } catch (Exception e) {
            logger.error("Failed to find user by id: " + userId, e);
        }
        return null;
    }

}
