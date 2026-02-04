package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.service.VerificationService;

import java.util.Scanner;

public class VerificationController {

    private static final Logger logger =
            LogManager.getLogger(VerificationController.class);

    private final VerificationService verificationService = new VerificationService();
    private final Scanner sc = new Scanner(System.in);

    public void generateCode(int userId) {
        logger.info("=== Generate Verification Code ===");

        verificationService.generateCode(userId);
        logger.info("Verification code generated.");
    }

    public boolean verifyCode(int userId) {
        logger.info("=== Verify Code ===");

        logger.info("Enter code:");
        String code = sc.nextLine();

        boolean valid = verificationService.verifyCode(userId, code);

        if (valid)
            logger.info("Code verified.");
        else
            logger.warn("Invalid or expired code.");

        return valid;
    }
}
