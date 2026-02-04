package org.example.service;

import org.example.dao.UserDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SecurityServiceTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private SecurityService service;

    @Test
    void testResetPassword() {

        when(userDao.updatePassword(eq(1), any()))
                .thenReturn(true);

        boolean result = service.resetPassword(1, "NewPass@123");
        assertTrue(result);

        verify(userDao).updatePassword(eq(1), any());
    }
}
