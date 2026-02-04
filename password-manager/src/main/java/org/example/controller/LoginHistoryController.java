package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.service.LoginHistoryService;

import java.util.List;

public class LoginHistoryController {

    private static final Logger logger =
            LogManager.getLogger(LoginHistoryController.class);

    private final LoginHistoryService service = new LoginHistoryService();

    public void showHistory(int userId) {
        logger.info("=== LOGIN HISTORY ===");

        List<String> list = service.getHistory(userId);

        if (list.isEmpty()) {
            logger.info("No login history found.");
            return;
        }

        for (String s : list)
            logger.info(s);
    }
}
