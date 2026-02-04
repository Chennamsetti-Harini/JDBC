package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.VerificationCodeDao;
import org.example.util.RandomCodeGenerator;

import java.sql.Timestamp;

public class VerificationService {

    private static final Logger logger =
            LogManager.getLogger(VerificationService.class);

    private final VerificationCodeDao dao;

    public VerificationService() {
        this.dao = new VerificationCodeDao();
    }

    public VerificationService(VerificationCodeDao dao) {
        this.dao = dao;
    }

    public String generateCode(int userId) {
        String code = RandomCodeGenerator.generate();
        Timestamp expiry =
                new Timestamp(System.currentTimeMillis() + 5 * 60 * 1000);

        dao.save(userId, code, expiry);
        logger.debug("OTP generated for userId=" + userId);
        return code;
    }

    public boolean verifyCode(int userId, String code) {
        boolean valid = dao.verify(userId, code);

        if (valid) {
            dao.markUsed(userId, code);
        }

        return valid;
    }
}
