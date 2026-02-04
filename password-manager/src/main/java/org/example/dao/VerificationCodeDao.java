package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

public class VerificationCodeDao {

    private static final Logger logger = LogManager.getLogger(VerificationCodeDao.class);

    public void save(int userId, String code, Timestamp expiry) {
        String sql = "INSERT INTO verification_codes (user_id, verification_code, expires_at) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, code);
            ps.setTimestamp(3, expiry);
            ps.executeUpdate();

            logger.info("OTP saved: userId=" + userId + ", expiresAt=" + expiry);

        } catch (Exception e) {
            logger.error("Failed to save OTP for userId=" + userId, e);
        }
    }

    public boolean verify(int userId, String code) {
        String sql = """
            SELECT 1 FROM verification_codes 
            WHERE user_id=? 
              AND verification_code=? 
              AND is_used=false 
              AND expires_at > NOW()
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, code);
            ResultSet rs = ps.executeQuery();

            boolean valid = rs.next();
            logger.info("OTP verify: userId=" + userId + ", result=" + valid);
            return valid;

        } catch (Exception e) {
            logger.error("Failed to verify OTP for userId=" + userId, e);
        }
        return false;
    }

    public void markUsed(int userId, String code) {
        String sql = """
            UPDATE verification_codes 
            SET is_used=true 
            WHERE user_id=? AND verification_code=?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, code);
            ps.executeUpdate();

            logger.info("OTP marked as used: userId=" + userId);

        } catch (Exception e) {
            logger.error("Failed to mark OTP as used for userId=" + userId, e);
        }
    }
}
