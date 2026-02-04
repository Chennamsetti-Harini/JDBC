package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.service.ActivityLogService;

import java.util.List;

public class ActivityLogController {

    private static final Logger logger =
            LogManager.getLogger(ActivityLogController.class);

    private final ActivityLogService service = new ActivityLogService();

    public void showLogs(int userId) {
        logger.info("=== ACTIVITY LOG ===");

        List<String> list = service.getLogs(userId);

        if (list.isEmpty()) {
            logger.info("No activities found.");
            return;
        }

        for (String s : list)
            logger.info(s);
    }
}
