package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.ActivityLogDao;
import org.example.dao.PasswordEntryDao;
import org.example.dao.UserDao;
import org.example.model.PasswordEntry;
import org.example.model.User;
import org.example.util.EncryptionUtil;
import org.example.util.InputValidator;
import org.example.util.PasswordUtil;

import java.util.List;

public class PasswordService {

    private static final Logger logger = LogManager.getLogger(PasswordService.class);

    private final PasswordEntryDao dao;
    private final ActivityLogDao logDao;
    private final UserDao userDao;

    public PasswordService() {
        this.dao = new PasswordEntryDao();
        this.logDao = new ActivityLogDao();
        this.userDao = new UserDao();
    }

    public PasswordService(
            PasswordEntryDao dao,
            ActivityLogDao logDao,
            UserDao userDao
    ) {
        this.dao = dao;
        this.logDao = logDao;
        this.userDao = userDao;
    }

    public boolean addPassword(int userId, String account, String username, String password, String notes) {

        if (!InputValidator.isStrongPassword(password)) {
            logger.debug("Weak password attempt for userId=" + userId);
            return false;
        }

        String encrypted = EncryptionUtil.encrypt(password);

        PasswordEntry p = new PasswordEntry();
        p.setUserId(userId);
        p.setAccountName(account);
        p.setUsername(username);
        p.setEncryptedPassword(encrypted);
        p.setNotes(notes);

        dao.add(p);
        logDao.log(userId, "ADD_PASSWORD", account);

        logger.debug("Password added: userId=" + userId + ", account=" + account);
        return true;
    }

    public boolean verifyMasterPassword(int userId, String inputPassword) {

        User user = userDao.findById(userId);
        if (user == null) {
            logger.debug("User not found for master password check: " + userId);
            return false;
        }

        boolean ok = PasswordUtil.verify(inputPassword, user.getMasterPassword());
        logger.debug("Master password verification for userId=" + userId + " = " + ok);
        return ok;
    }

    public List<PasswordEntry> viewPasswords(int userId, String masterPassword) {

        if (!verifyMasterPassword(userId, masterPassword)) {
            logger.debug("Master password verification failed for userId=" + userId);
            return List.of();
        }

        logger.debug("View passwords: userId=" + userId);
        return dao.getAll(userId);
    }


    public boolean updatePassword(int id, String newPassword) {

        if (!InputValidator.isStrongPassword(newPassword)) {
            logger.debug("Weak password update attempt: id=" + id);
            return false;
        }

        String encrypted = EncryptionUtil.encrypt(newPassword);
        dao.update(id, encrypted);

        logger.debug("Password updated: id=" + id);
        return true;
    }

    public boolean deletePassword(int id) {
        dao.delete(id);
        logger.debug("Password deleted: id=" + id);
        return true;
    }

    public List<PasswordEntry> searchPassword(int userId, String keyword) {
        logger.debug("Password search: userId=" + userId + ", keyword=" + keyword);
        return dao.search(userId, keyword);
    }
}
