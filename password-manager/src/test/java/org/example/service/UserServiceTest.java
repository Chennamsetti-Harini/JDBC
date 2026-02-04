package org.example.service;

import org.example.dao.ActivityLogDao;
import org.example.dao.UserDao;
import org.example.model.User;
import org.example.util.InputValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserDao userDao;

    @Mock
    private ActivityLogDao logDao;

    @InjectMocks
    private UserService service;

    @Test
    void testRegister() {

        try (MockedStatic<InputValidator> validatorMock =
                     mockStatic(InputValidator.class)) {

            validatorMock.when(() -> InputValidator.isValidEmail(anyString()))
                    .thenReturn(true);

            validatorMock.when(() -> InputValidator.isStrongPassword(anyString()))
                    .thenReturn(true);

            when(userDao.findByEmail(anyString()))
                    .thenReturn(null);

            when(userDao.createUser(any(User.class)))
                    .thenReturn(1);

            boolean result = service.register(
                    "Test User",
                    "test@gmail.com",
                    "Test@123"
            );

            assertTrue(result);

            verify(logDao)
                    .log(1, "REGISTER", "New user registered");
        }
    }
}
