package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.LoginHistoryDao;

import java.util.List;

public class LoginHistoryService {

    private static final Logger logger = LogManager.getLogger(LoginHistoryService.class);
    private final LoginHistoryDao dao = new LoginHistoryDao();

    public List<String> getHistory(int userId) {
        logger.debug("Fetching login history for userId=" + userId);
        return dao.getByUserId(userId);
    }
}
