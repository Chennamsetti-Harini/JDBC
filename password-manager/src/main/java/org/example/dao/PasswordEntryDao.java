package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;
import org.example.model.PasswordEntry;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PasswordEntryDao {

    private static final Logger logger = LogManager.getLogger(PasswordEntryDao.class);

    public void add(PasswordEntry p) {
        String sql = "INSERT INTO password_entries (user_id, account_name, username, encrypted_password, notes) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getUserId());
            ps.setString(2, p.getAccountName());
            ps.setString(3, p.getUsername());
            ps.setString(4, p.getEncryptedPassword());
            ps.setString(5, p.getNotes());
            ps.executeUpdate();

            logger.info("Password entry added: userId=" + p.getUserId() +
                    ", account=" + p.getAccountName());

        } catch (Exception e) {
            logger.error("Failed to add password entry for userId=" + p.getUserId(), e);
        }
    }

    public List<PasswordEntry> getAll(int userId) {
        List<PasswordEntry> list = new ArrayList<>();
        String sql = "SELECT * FROM password_entries WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PasswordEntry p = new PasswordEntry();
                p.setPasswordId(rs.getInt("password_id"));
                p.setAccountName(rs.getString("account_name"));
                p.setUsername(rs.getString("username"));
                p.setEncryptedPassword(rs.getString("encrypted_password"));
                p.setNotes(rs.getString("notes"));
                list.add(p);
            }

            logger.info("Fetched all password entries for userId=" + userId);

        } catch (Exception e) {
            logger.error("Failed to fetch password entries for userId=" + userId, e);
        }
        return list;
    }

    public void update(int id, String encryptedPassword) {
        String sql = "UPDATE password_entries SET encrypted_password=? WHERE password_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, encryptedPassword);
            ps.setInt(2, id);
            ps.executeUpdate();

            logger.info("Password entry updated: id=" + id);

        } catch (Exception e) {
            logger.error("Failed to update password entry: id=" + id, e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM password_entries WHERE password_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            logger.info("Password entry deleted: id=" + id);

        } catch (Exception e) {
            logger.error("Failed to delete password entry: id=" + id, e);
        }
    }

    public List<PasswordEntry> search(int userId, String keyword) {
        List<PasswordEntry> list = new ArrayList<>();
        String sql = "SELECT * FROM password_entries WHERE user_id=? AND account_name LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PasswordEntry p = new PasswordEntry();
                p.setPasswordId(rs.getInt("password_id"));
                p.setAccountName(rs.getString("account_name"));
                p.setUsername(rs.getString("username"));
                p.setEncryptedPassword(rs.getString("encrypted_password"));
                list.add(p);
            }

            logger.info("Password search: userId=" + userId + ", keyword=" + keyword);

        } catch (Exception e) {
            logger.error("Failed to search passwords for userId=" + userId +
                    ", keyword=" + keyword, e);
        }
        return list;
    }
}
