package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.dao.SecurityQuestionDao;
import org.example.dao.UserDao;
import org.example.dao.UserSecurityAnswerDao;
import org.example.model.SecurityQuestion;
import org.example.model.User;
import org.example.util.InputValidator;
import org.example.util.PasswordUtil;

import java.util.List;

public class SecurityService {

    private static final Logger logger = LogManager.getLogger(SecurityService.class);

    private final SecurityQuestionDao questionDao;
    private final UserSecurityAnswerDao answerDao;
    private final UserDao userDao;
    private final VerificationService verificationService;

    public SecurityService() {
        this.questionDao = new SecurityQuestionDao();
        this.answerDao = new UserSecurityAnswerDao();
        this.userDao = new UserDao();
        this.verificationService = new VerificationService();
    }
    public SecurityService(
            SecurityQuestionDao questionDao,
            UserSecurityAnswerDao answerDao,
            UserDao userDao,
            VerificationService verificationService
    ) {
        this.questionDao = questionDao;
        this.answerDao = answerDao;
        this.userDao = userDao;
        this.verificationService = verificationService;
    }

    public List<SecurityQuestion> getQuestions() {
        return questionDao.getAll();
    }

    public void saveAnswer(int userId, int questionId, String answer) {
        String hash = PasswordUtil.hash(answer);
        answerDao.save(userId, questionId, hash);
    }

    public boolean verifyEmail(String email) {
        return InputValidator.isValidEmail(email);
    }

    public User findUser(String email) {
        return userDao.findByEmail(email);
    }

    public boolean verifyAnswers(int userId, List<SecurityQuestion> questions, List<String> answers) {

        for (int i = 0; i < questions.size(); i++) {
            String hash = PasswordUtil.hash(answers.get(i));
            if (!answerDao.verify(userId, questions.get(i).getQuestionId(), hash))
                return false;
        }
        return true;
    }

    public String generateOtp(int userId) {
        return verificationService.generateCode(userId);
    }

    public boolean verifyOtp(int userId, String code) {
        return verificationService.verifyCode(userId, code);
    }

    public boolean resetPassword(int userId, String newPassword) {

        if (!InputValidator.isStrongPassword(newPassword))
            return false;

        userDao.updatePassword(userId, PasswordUtil.hash(newPassword));
        return true;
    }
}
