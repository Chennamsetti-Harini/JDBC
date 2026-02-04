package org.example.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.PasswordEntry;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PasswordEntryDaoTest {

    private static final Logger logger =
            LogManager.getLogger(PasswordEntryDaoTest.class);

    private final PasswordEntryDao dao = new PasswordEntryDao();

    @Test
    void testAddAndGetAll() {

        PasswordEntry p = new PasswordEntry();
        p.setUserId(1);
        p.setAccountName("github");
        p.setUsername("tester");
        p.setEncryptedPassword("encrypted");
        p.setNotes("test");

        dao.add(p);
        logger.info("Password entry added");

        List<PasswordEntry> list = dao.getAll(1);
        assertFalse(list.isEmpty());

        logger.info("Passwords fetched: " + list.size());
    }
}
