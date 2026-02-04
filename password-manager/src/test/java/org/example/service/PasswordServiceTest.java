package org.example.service;

import org.example.dao.ActivityLogDao;
import org.example.dao.PasswordEntryDao;
import org.example.dao.UserDao;
import org.example.model.PasswordEntry;
import org.example.model.User;
import org.example.util.EncryptionUtil;
import org.example.util.PasswordUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PasswordServiceTest {

    @Mock
    private PasswordEntryDao passwordEntryDao;

    @Mock
    private ActivityLogDao activityLogDao;

    @Mock
    private UserDao userDao;

    @InjectMocks
    private PasswordService service;

    @Test
    void testAddAndViewPasswords() {

        PasswordEntry entry = new PasswordEntry();
        entry.setPasswordId(1);
        entry.setUserId(1);
        entry.setAccountName("github");
        entry.setUsername("tester");
        entry.setEncryptedPassword(
                EncryptionUtil.encrypt("Github@123")
        );

        when(passwordEntryDao.getAll(1))
                .thenReturn(List.of(entry));

        User u = new User();
        u.setUserId(1);
        u.setMasterPassword(PasswordUtil.hash("Master@123"));
        when(userDao.findById(1)).thenReturn(u);

        boolean added = service.addPassword(
                1,
                "github",
                "tester",
                "Github@123",
                "test"
        );

        assertTrue(added);

        List<PasswordEntry> list =
                service.viewPasswords(1, "Master@123");

        assertEquals(1, list.size());
        assertEquals("github", list.get(0).getAccountName());

        verify(passwordEntryDao).add(any());
        verify(activityLogDao).log(1, "ADD_PASSWORD", "github");
    }
}
