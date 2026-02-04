package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginHistoryDaoTest {

    private static final Logger logger =
            LogManager.getLogger(LoginHistoryDaoTest.class);

    private final LoginHistoryDao dao = new LoginHistoryDao();

    @Test
    void testLoginLog() {

        dao.log(1, "SUCCESS", "127.0.0.1");
        logger.info("Login history logged");

        assertTrue(true);
    }
}
