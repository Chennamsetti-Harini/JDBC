package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

class VerificationCodeDaoTest {

    private static final Logger logger =
            LogManager.getLogger(VerificationCodeDaoTest.class);

    private final VerificationCodeDao dao = new VerificationCodeDao();

    @Test
    void testSaveAndVerify() {

        String code = "123456";
        Timestamp expiry =
                new Timestamp(System.currentTimeMillis() + 60000);

        dao.save(1, code, expiry);
        logger.info("OTP saved");

        boolean valid = dao.verify(1, code);
        assertTrue(valid);

        dao.markUsed(1, code);
        boolean reused = dao.verify(1, code);
        assertFalse(reused);

        logger.info("OTP verified and marked used");
    }
}
