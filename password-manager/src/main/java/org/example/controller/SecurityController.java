package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.SecurityQuestion;
import org.example.model.User;
import org.example.service.SecurityService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecurityController {

    private static final Logger logger =
            LogManager.getLogger(SecurityController.class);

    private final SecurityService securityService = new SecurityService();
    private final Scanner sc = new Scanner(System.in);

    public void setupQuestions(int userId) {
        logger.info("=== Setup Security Questions ===");

        List<SecurityQuestion> questions = securityService.getQuestions();

        for (SecurityQuestion q : questions) {
            logger.info(q.getQuestionText());
            String answer = sc.nextLine();
            securityService.saveAnswer(userId, q.getQuestionId(), answer);
        }

        logger.info("Security questions updated.");
    }

    public void recoverAccount() {
        logger.info("=== Account Recovery ===");

        logger.info("Email:");
        String email = sc.nextLine();

        if (!securityService.verifyEmail(email)) {
            logger.warn("Invalid email format.");
            return;
        }

        User user = securityService.findUser(email);
        if (user == null) {
            logger.warn("User not found.");
            return;
        }

        List<SecurityQuestion> questions = securityService.getQuestions();
        List<String> answers = new ArrayList<>();

        for (SecurityQuestion q : questions) {
            logger.info(q.getQuestionText());
            answers.add(sc.nextLine());
        }

        if (!securityService.verifyAnswers(user.getUserId(), questions, answers)) {
            logger.warn("Security answers incorrect.");
            return;
        }

        String otp = securityService.generateOtp(user.getUserId());
        logger.info("OTP (demo): " + otp);

        logger.info("Enter OTP:");
        String code = sc.nextLine();

        if (!securityService.verifyOtp(user.getUserId(), code)) {
            logger.warn("Invalid or expired OTP.");
            return;
        }

        logger.info("Enter new password:");
        String newPass = sc.nextLine();

        if (securityService.resetPassword(user.getUserId(), newPass)) {
            logger.info("Password reset successful.");
        } else {
            logger.warn("Weak password.");
        }
    }
}
