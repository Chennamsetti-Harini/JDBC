package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.config.DBConnection;
import org.example.model.SecurityQuestion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SecurityQuestionDao {

    private static final Logger logger = LogManager.getLogger(SecurityQuestionDao.class);

    public List<SecurityQuestion> getAll() {
        List<SecurityQuestion> list = new ArrayList<>();
        String sql = "SELECT * FROM security_questions";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                SecurityQuestion q = new SecurityQuestion();
                q.setQuestionId(rs.getInt("question_id"));
                q.setQuestionText(rs.getString("question_text"));
                list.add(q);
            }

            logger.info("Fetched " + list.size() + " security questions");

        } catch (Exception e) {
            logger.error("Failed to fetch security questions", e);
        }

        return list;
    }
}
