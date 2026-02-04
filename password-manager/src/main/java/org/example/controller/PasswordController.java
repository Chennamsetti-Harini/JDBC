package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.PasswordEntry;
import org.example.service.PasswordService;
import org.example.util.EncryptionUtil;

import java.util.List;
import java.util.Scanner;

public class PasswordController {

    private static final Logger logger =
            LogManager.getLogger(PasswordController.class);

    private final PasswordService passwordService = new PasswordService();
    private final Scanner sc = new Scanner(System.in);

    public void addPassword(int userId) {
        logger.info("=== Add Password ===");

        logger.info("Account Name:");
        String account = sc.nextLine();

        logger.info("Username:");
        String username = sc.nextLine();

        logger.info("Password:");
        String password = sc.nextLine();

        logger.info("Notes:");
        String notes = sc.nextLine();

        boolean success = passwordService.addPassword(userId, account, username, password, notes);

        if (success)
            logger.info("Password saved.");
        else
            logger.warn("Weak password.");
    }

    public void viewPasswords(int userId) {

        logger.info("Enter master password:");
        String masterPassword = sc.nextLine();

        List<PasswordEntry> list =
                passwordService.viewPasswords(userId, masterPassword);

        if (list.isEmpty()) {
            logger.warn("Invalid master password or no passwords.");
            return;
        }

        for (PasswordEntry p : list) {
            String decrypted = EncryptionUtil.decrypt(p.getEncryptedPassword());
            logger.info(
                    p.getPasswordId() + " | " +
                            p.getAccountName() + " | " +
                            p.getUsername() + " | " +
                            decrypted
            );
        }
    }

    public void updatePassword(int passwordId) {
        logger.info("=== Update Password ===");

        logger.info("New Password:");
        String newPassword = sc.nextLine();

        boolean success = passwordService.updatePassword(passwordId, newPassword);

        if (success)
            logger.info("Password updated.");
        else
            logger.warn("Weak password.");
    }

    public void deletePassword(int passwordId) {
        passwordService.deletePassword(passwordId);
        logger.info("Password deleted.");
    }

    public void searchPassword(int userId) {
        logger.info("Search account:");
        String keyword = sc.nextLine();

        List<PasswordEntry> list = passwordService.searchPassword(userId, keyword);

        if (list.isEmpty()) {
            logger.info("No accounts found.");
            return;
        }

        for (PasswordEntry p : list) {
            String decrypted = EncryptionUtil.decrypt(p.getEncryptedPassword());
            logger.info(
                    p.getAccountName() + " | " +
                            p.getUsername() + " | " +
                            decrypted
            );
        }
    }
}
