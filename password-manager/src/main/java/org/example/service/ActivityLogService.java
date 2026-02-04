package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.ActivityLogDao;

import java.util.List;

public class ActivityLogService {

    private static final Logger logger = LogManager.getLogger(ActivityLogService.class);
    private final ActivityLogDao dao = new ActivityLogDao();

    public List<String> getLogs(int userId) {
        logger.debug("Fetching activity logs for userId=" + userId);
        return dao.getByUserId(userId);
    }
}
