package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.User;
import org.example.util.PasswordUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDaoTest {

    private static final Logger logger =
            LogManager.getLogger(UserDaoTest.class);

    private final UserDao dao = new UserDao();

    @Test
    void testCreateAndFindUser() {

        User user = new User();
        user.setName("DAO Test");
        user.setEmail("dao" + System.currentTimeMillis() + "@gmail.com");
        user.setMasterPassword(PasswordUtil.hash("Dao@123"));

        int id = dao.createUser(user);
        assertTrue(id > 0);

        logger.info("User created with id=" + id);

        User fetched = dao.findByEmail(user.getEmail());
        assertNotNull(fetched);
        assertEquals(user.getEmail(), fetched.getEmail());

        logger.info("User fetched successfully");
    }
}
