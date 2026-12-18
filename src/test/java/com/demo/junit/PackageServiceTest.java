package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.PackageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PackageServiceTest {
    private final PackageService service = new PackageService();

    @BeforeEach
    void reset() {
        DataStore.getInstance().reset();
    }

    @Test
    void TC_JU_12() {
        var pkg = service.create(" abc ", "Spa", 20000000, 100, "Cat");
        assertEquals("ABC", pkg.getCode());
        assertEquals(100, service.findById(pkg.getId()).getDailySlots());
    }

    @Test
    void TC_JU_13() {
        var pkg = service.create("ABC", "Spa", 1, 0, "Cat");
        assertEquals("ABC", pkg.getCode());
        assertEquals(0, service.findById(pkg.getId()).getDailySlots());
    }

    @Test
    void TC_JU_14() {
        assertThrows(IllegalArgumentException.class, () -> service.create("pk-001", "Spa", 1, 1, "Cat"));
    }

    @Test
    void TC_JU_15() {
        assertThrows(IllegalArgumentException.class, () -> service.create("AB", "Spa", 1, 1, "Cat"));
    }

    @Test
    void TC_JU_16() {
        assertThrows(IllegalArgumentException.class, () -> service.create("ABC", "Spa", 0, 1, "Cat"));
    }

    @Test
    void TC_JU_17() {
        assertThrows(IllegalArgumentException.class, () -> service.create("ABC", "Spa", 20000001, 1, "Cat"));
    }

    @Test
    void TC_JU_18() {
        assertThrows(IllegalArgumentException.class, () -> service.create("ABC", "Spa", 1, -1, "Cat"));
    }

    @Test
    void TC_JU_19() {
        assertThrows(IllegalArgumentException.class, () -> service.create("ABC", "Spa", 1, 101, "Cat"));
    }

    @Test
    void TC_JU_20() {
        assertEquals(2, service.search("mÈo").size());
    }
}
