package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {
    private final AuthService service = new AuthService();

    @BeforeEach
    void reset() {
        DataStore.getInstance().reset();
    }

    @Test
    void TC_JU_01() {
        assertEquals("ADMIN", service.login(" admin ", "Admin123").getRole());
    }

    @Test
    void TC_JU_02() {
        assertNull(service.login("staff", "abc"));
    }

    @Test
    void TC_JU_03() {
        assertEquals("Tài khoản đã bị khóa", assertThrows(IllegalStateException.class,
                () -> service.login("locked", "Locked123")).getMessage());
    }

    @Test
    void TC_JU_04() {
        assertFalse(service.isValidPassword("a1234"));
    }

    @Test
    void TC_JU_05() {
        assertTrue(service.isValidPassword("a12345"));
    }

    @Test
    void TC_JU_06() {
        assertTrue(service.isValidPassword("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1"));
    }

    @Test
    void TC_JU_07() {
        assertFalse(service.isValidPassword("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1"));
    }

    @Test
    void TC_JU_08() {
        assertFalse(service.isValidPassword("ab cd1"));
    }

    @Test
    void TC_JU_09() {
        assertFalse(service.isValidPassword("abcdef"));
    }

    @Test
    void TC_JU_10() {
        var user = service.register("neo", "n@a.vn", "Abc123", "Abc123");
        assertEquals("USER", user.getRole());
        assertTrue(user.isActive());
        assertNotNull(service.login("neo", "Abc123"));
    }

    @Test
    void TC_JU_11() {
        assertThrows(IllegalArgumentException.class, () -> service.register("neo", "admin@petspa.vn", "Abc123", "Abc123"));
    }
}
