package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.controller.*;
import org.example.model.User;

import java.util.Scanner;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);
    private static final Scanner sc = new Scanner(System.in);

    private static final UserController userController = new UserController();
    private static final AuthController authController = new AuthController();
    private static final PasswordController passwordController = new PasswordController();
    private static final SecurityController securityController = new SecurityController();
    private static final VerificationController verificationController = new VerificationController();
    private static final LoginHistoryController loginHistoryController = new LoginHistoryController();
    private static final ActivityLogController activityLogController = new ActivityLogController();

    private static User loggedInUser = null;

    public static void main(String[] args) {
        logger.info("Password Manager started");

        while (true) {
            if (loggedInUser == null) {
                showGuestMenu();
            } else {
                showUserMenu();
            }
        }
    }
    private static void showGuestMenu() {
        logger.info("=== PASSWORD MANAGER ===");
        logger.info("1. Register");
        logger.info("2. Login");
        logger.info("3. Forgot Password");
        logger.info("0. Exit");
        logger.info("Choose:");

        String input = sc.nextLine();

        if (!input.matches("\\d+")) {
            logger.warn("Invalid input. Enter a number.");
            return;
        }

        int choice = Integer.parseInt(input);

        switch (choice) {
            case 1 -> userController.register();
            case 2 -> loggedInUser = authController.login();
            case 3 -> securityController.recoverAccount();
            case 0 -> System.exit(0);
            default -> logger.warn("Invalid choice");
        }
    }
    private static void showUserMenu() {
        logger.info("=== WELCOME " + loggedInUser.getName() + " ===");
        logger.info("1. Add Password");
        logger.info("2. View Passwords");
        logger.info("3. Search Password");
        logger.info("4. Update Password");
        logger.info("5. Delete Password");
        logger.info("6. Update Profile");
        logger.info("7. Setup Security Questions");
        logger.info("8. Generate Verification Code");
        logger.info("9. View Activity Log");
        logger.info("10. View Login History");
        logger.info("11. Log Out");
        logger.info("Choose:");

        String input = sc.nextLine();

        if (!input.matches("\\d+")) {
            logger.warn("Invalid input. Enter a number.");
            return;
        }

        int choice = Integer.parseInt(input);

        switch (choice) {
            case 1 -> passwordController.addPassword(loggedInUser.getUserId());
            case 2 -> passwordController.viewPasswords(loggedInUser.getUserId());
            case 3 -> passwordController.searchPassword(loggedInUser.getUserId());
            case 4 -> {
                logger.info("Password ID:");
                String idInput = sc.nextLine();
                if (!idInput.matches("\\d+")) {
                    logger.warn("Invalid ID");
                    return;
                }
                passwordController.updatePassword(Integer.parseInt(idInput));
            }
            case 5 -> {
                logger.info("Password ID:");
                String idInput = sc.nextLine();
                if (!idInput.matches("\\d+")) {
                    logger.warn("Invalid ID");
                    return;
                }
                passwordController.deletePassword(Integer.parseInt(idInput));
            }
            case 6 -> userController.updateProfile(loggedInUser.getUserId());
            case 7 -> securityController.setupQuestions(loggedInUser.getUserId());
            case 8 -> verificationController.generateCode(loggedInUser.getUserId());
            case 9 -> activityLogController.showLogs(loggedInUser.getUserId());
            case 10 -> loginHistoryController.showHistory(loggedInUser.getUserId());
            case 11 -> {
                authController.logout();
                loggedInUser = null;
            }
            default -> logger.warn("Invalid choice");
        }
    }
}
