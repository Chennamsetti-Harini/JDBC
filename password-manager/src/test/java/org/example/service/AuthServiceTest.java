package org.example.service;

import org.example.dao.LoginHistoryDao;
import org.example.dao.UserDao;
import org.example.model.User;
import org.example.util.PasswordUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserDao userDao;

    @Mock
    private LoginHistoryDao loginHistoryDao;

    @InjectMocks
    private AuthService authService;

    @Test
    void testLogin() {
        User user = new User();
        user.setUserId(1);
        user.setEmail("serviceuser@gmail.com");
        user.setMasterPassword(PasswordUtil.hash("Service@123"));

        when(userDao.findByEmail("serviceuser@gmail.com"))
                .thenReturn(user);

        User result = authService.login("serviceuser@gmail.com", "Service@123");

        assertNotNull(result);
        assertEquals("serviceuser@gmail.com", result.getEmail());

        verify(loginHistoryDao)
                .log(1, "SUCCESS", "127.0.0.1");
    }
}
