package org.example.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final Logger logger = LogManager.getLogger(DBConnection.class);

    private static final String URL = "jdbc:mysql://localhost:3306/password_manager_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Harini@2102";

    private DBConnection() {}

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            logger.debug("MySQL Driver loaded successfully");
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            logger.error("MySQL Driver not found", e);
        } catch (SQLException e) {
            logger.error("Database connection failed", e);
        }
        return null;
    }
}
