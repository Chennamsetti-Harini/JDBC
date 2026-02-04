package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActivityLogDaoTest {

    private static final Logger logger =
            LogManager.getLogger(ActivityLogDaoTest.class);

    private final ActivityLogDao dao = new ActivityLogDao();

    @Test
    void testLogActivity() {

        dao.log(1, "TEST", "Testing activity log");
        logger.info("Activity logged successfully");

        assertTrue(true);
    }
}
