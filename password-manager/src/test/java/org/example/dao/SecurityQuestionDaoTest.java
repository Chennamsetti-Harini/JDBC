package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.SecurityQuestion;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SecurityQuestionDaoTest {

    private static final Logger logger =
            LogManager.getLogger(SecurityQuestionDaoTest.class);

    private final SecurityQuestionDao dao =
            new SecurityQuestionDao();

    @Test
    void testGetQuestions() {

        List<SecurityQuestion> list = dao.getAll();
        assertFalse(list.isEmpty());

        logger.info("Security questions loaded: " + list.size());
    }
}
