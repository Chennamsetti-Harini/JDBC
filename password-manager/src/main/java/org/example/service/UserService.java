package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.ActivityLogDao;
import org.example.dao.UserDao;
import org.example.model.User;
import org.example.util.PasswordUtil;

public class UserService {

    private static final Logger logger = LogManager.getLogger(UserService.class);

    private final UserDao userDao;
    private final ActivityLogDao logDao;

    public UserService(UserDao userDao, ActivityLogDao logDao) {
        this.userDao = userDao;
        this.logDao = logDao;
    }

    public UserService() {
        this(new UserDao(), new ActivityLogDao());
    }

    public boolean register(String name, String email, String password) {

        if (email == null || !email.contains("@")) return false;
        if (password == null || password.length() < 6) return false;

        if (userDao.findByEmail(email) != null) return false;

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setMasterPassword(PasswordUtil.hash(password));

        int id = userDao.createUser(user);

        if (id > 0) {
            logDao.log(id, "REGISTER", "New user registered");
            logger.debug("User registered: " + email);
            return true;
        }
        return false;
    }

    public boolean updateProfile(int userId, String name, String email) {

        User existing = userDao.findByEmail(email);

        if (existing != null && existing.getUserId() != userId)
            return false;

        User user = new User();
        user.setUserId(userId);
        user.setName(name);
        user.setEmail(email);

        boolean success = userDao.updateUser(user);

        if (success) {
            logDao.log(userId, "UPDATE_PROFILE", "Profile updated");
            logger.debug("Profile updated: userId=" + userId);
        }
        return success;
    }
}
