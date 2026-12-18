package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.SpaBillService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SpaBillServiceTest {
    private final SpaBillService service = new SpaBillService();

    @BeforeEach
    void reset() {
        DataStore.getInstance().reset();
    }

    @Test
    void TC_JU_21() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateBill(100000, 0, null));
    }

    @Test
    void TC_JU_22() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateBill(100000, 21, null));
    }

    @Test
    void TC_JU_23() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateBill(0, 1, null));
    }

    @Test
    void TC_JU_24() {
        assertEquals(180000, service.calculateBill(100000, 2, null), 0.001);
    }

    @Test
    void TC_JU_25() {
        assertEquals(360000, service.calculateBill(100000, 4, null), 0.001);
    }

    @Test
    void TC_JU_26() {
        assertEquals(425000, service.calculateBill(100000, 5, null), 0.001);
    }

    @Test
    void TC_JU_27() {
        assertEquals(1700000, service.calculateBill(100000, 20, null), 0.001);
    }

    @Test
    void TC_JU_28() {
        assertEquals(540000, service.calculateBill(300000, 2, "PAW15"), 0.001);
    }

    @Test
    void TC_JU_29() {
        assertEquals(510000, service.calculateBill(600000, 1, " paw15 "), 0.001);
    }

    @Test
    void TC_JU_30() {
        assertEquals(2700000, service.calculateBill(3000000, 1, "PAW15"), 0.001);
    }

    @Test
    void TC_JU_31() {
        assertEquals(2400000, service.calculateBill(3000000, 1, "VIPPET25"), 0.001);
    }

    @Test
    void TC_JU_32() {
        assertEquals(75001, service.calculateBill(100001, 1, "VIPPET25"), 0.001);
    }

    @Test
    void TC_JU_33() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateBill(100000, 1, "BAD"));
    }
}
