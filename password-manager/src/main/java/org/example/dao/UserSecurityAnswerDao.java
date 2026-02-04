package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserSecurityAnswerDao {

    private static final Logger logger = LogManager.getLogger(UserSecurityAnswerDao.class);

    public void save(int userId, int questionId, String answerHash) {

        String sql = """
            INSERT INTO user_security_answers (user_id, question_id, answer_hash)
            VALUES (?, ?, ?)
            ON DUPLICATE KEY UPDATE answer_hash = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, questionId);
            ps.setString(3, answerHash);
            ps.setString(4, answerHash);
            ps.executeUpdate();

            logger.info("Security answer saved/updated: userId=" + userId +
                    ", questionId=" + questionId);

        } catch (Exception e) {
            logger.error("Failed to save security answer: userId=" + userId +
                    ", questionId=" + questionId, e);
        }
    }

    public boolean verify(int userId, int questionId, String answerHash) {
        String sql = "SELECT 1 FROM user_security_answers WHERE user_id=? AND question_id=? AND answer_hash=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, questionId);
            ps.setString(3, answerHash);
            ResultSet rs = ps.executeQuery();

            boolean result = rs.next();
            logger.info("Security answer verify: userId=" + userId +
                    ", questionId=" + questionId +
                    ", result=" + result);

            return result;

        } catch (Exception e) {
            logger.error("Failed to verify security answer: userId=" + userId +
                    ", questionId=" + questionId, e);
        }

        return false;
    }
}
