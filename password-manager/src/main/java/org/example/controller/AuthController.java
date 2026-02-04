package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.User;
import org.example.service.AuthService;

import java.util.Scanner;

public class AuthController {

    private static final Logger logger =
            LogManager.getLogger(AuthController.class);

    private final AuthService authService = new AuthService();
    private final Scanner sc = new Scanner(System.in);

    public User login() {
        logger.info("=== Login ===");

        logger.info("Email:");
        String email = sc.nextLine();

        logger.info("Master Password:");
        String password = sc.nextLine();

        User user = authService.login(email, password);

        if (user != null)
            logger.info("Login successful!");
        else
            logger.warn("Invalid credentials!");

        return user;
    }

    public void logout() {
        authService.logout();
        logger.info("Logged out successfully.");
    }
}
