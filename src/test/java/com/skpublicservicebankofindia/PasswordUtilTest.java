package com.skpublicservicebankofindia;

import com.skpublicservicebankofindia.util.PasswordUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordUtilTest {

    @Test
    public void testPasswordHashingAndVerification() {
        String plainPassword = "TestSecretPassword@123";
        String hashed = PasswordUtil.hashPassword(plainPassword);

        assertNotNull(hashed);
        assertNotEquals(plainPassword, hashed);
        assertTrue(PasswordUtil.checkPassword(plainPassword, hashed));
        assertFalse(PasswordUtil.checkPassword("WrongPassword", hashed));
    }
}
