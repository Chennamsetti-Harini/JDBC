package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.util.PasswordUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserSecurityAnswerDaoTest {

    private static final Logger logger =
            LogManager.getLogger(UserSecurityAnswerDaoTest.class);

    private final UserSecurityAnswerDao dao =
            new UserSecurityAnswerDao();

    @Test
    void testSaveAndVerifyAnswer() {

        int userId = 1;
        int questionId = 1;

        String answer = "mydog";
        String hash = PasswordUtil.hash(answer);

        dao.save(userId, questionId, hash);
        logger.info("Security answer saved");

        boolean valid = dao.verify(userId, questionId, hash);
        assertTrue(valid);

        boolean invalid = dao.verify(
                userId,
                questionId,
                PasswordUtil.hash("wrong")
        );
        assertFalse(invalid);

        logger.info("Security answer verification tested");
    }
}
