package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.service.UserService;

import java.util.Scanner;

public class UserController {

    private static final Logger logger =
            LogManager.getLogger(UserController.class);

    private final UserService userService = new UserService();
    private final Scanner sc = new Scanner(System.in);

    public void register() {
        logger.info("=== Register ===");

        logger.info("Name:");
        String name = sc.nextLine();

        logger.info("Email:");
        String email = sc.nextLine();

        logger.info("Master Password:");
        String password = sc.nextLine();

        boolean success = userService.register(name, email, password);

        if (success)
            logger.info("Registration successful!");
        else
            logger.warn("Registration failed!");
    }

    public void updateProfile(int userId) {
        logger.info("=== Update Profile ===");

        logger.info("New Name:");
        String name = sc.nextLine();

        logger.info("New Email:");
        String email = sc.nextLine();

        boolean success = userService.updateProfile(userId, name, email);

        if (success)
            logger.info("Profile updated!");
        else
            logger.warn("Update failed!");
    }
}
