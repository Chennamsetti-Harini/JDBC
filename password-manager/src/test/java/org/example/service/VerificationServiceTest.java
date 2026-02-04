package org.example.service;

import org.example.dao.VerificationCodeDao;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VerificationServiceTest {

    @Test
    void testGenerateAndVerifyOtp() {

        VerificationCodeDao dao =
                Mockito.mock(VerificationCodeDao.class);

        VerificationService service =
                new VerificationService(dao);

        when(dao.verify(eq(1), anyString()))
                .thenReturn(true);

        String otp = service.generateCode(1);
        assertNotNull(otp);

        boolean valid = service.verifyCode(1, otp);
        assertTrue(valid);

        verify(dao).markUsed(eq(1), anyString());
    }
}
