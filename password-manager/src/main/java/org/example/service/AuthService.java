package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.LoginHistoryDao;
import org.example.dao.UserDao;
import org.example.model.User;
import org.example.util.PasswordUtil;

public class AuthService {

    private static final Logger logger = LogManager.getLogger(AuthService.class);

    private final UserDao userDao;
    private final LoginHistoryDao loginDao;

    private User currentUser;

    public AuthService() {
        this.userDao = new UserDao();
        this.loginDao = new LoginHistoryDao();
    }

    public AuthService(UserDao userDao, LoginHistoryDao loginDao) {
        this.userDao = userDao;
        this.loginDao = loginDao;
    }

    public User login(String email, String password) {
        User user = userDao.findByEmail(email);

        if (user != null && PasswordUtil.verify(password, user.getMasterPassword())) {
            currentUser = user;
            loginDao.log(user.getUserId(), "SUCCESS", "127.0.0.1");
            logger.debug("Login success for user: " + email);
            return user;
        }

        if (user != null) {
            loginDao.log(user.getUserId(), "FAIL", "127.0.0.1");
            logger.debug("Login failed for user: " + email);
        } else {
            logger.debug("Login attempt for non-existing user: " + email);
        }

        return null;
    }

    public void logout() {
        if (currentUser != null) {
            logger.debug("User logged out: " + currentUser.getEmail());
        }
        currentUser = null;
    }

    public boolean changePassword(int userId, String newPassword) {
        String hashed = PasswordUtil.hash(newPassword);
        boolean success = userDao.updatePassword(userId, hashed);

        if (success)
            logger.debug("Password changed for userId=" + userId);
        else
            logger.debug("Password change failed for userId=" + userId);

        return success;
    }

    public boolean verifyMasterPassword(int userId, String inputPassword) {
        User user = userDao.findById(userId);

        if (user == null) {
            logger.debug("Master password check failed: user not found, userId=" + userId);
            return false;
        }

        boolean valid = PasswordUtil.verify(inputPassword, user.getMasterPassword());

        if (valid)
            logger.debug("Master password verified for userId=" + userId);
        else
            logger.debug("Master password invalid for userId=" + userId);

        return valid;
    }
}
