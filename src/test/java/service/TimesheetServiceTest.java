
package test.java.service;

import org.junit.jupiter.api.Test;

import service.TimesheetService;
import exception.InvalidTimesheetException;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TimesheetServiceTest {

    private final TimesheetService service =
            new TimesheetService();

    // TC03.1: Negative hours should be rejected
    @Test
    void testNegativeHours() {

        assertThrows(
                InvalidTimesheetException.class,
                () -> service.validateHours(
                        new BigDecimal("-1"))
        );
    }

    // TC03.2: Exactly 24 hours should be accepted
    @Test
    void testMaximumHours() {

        assertDoesNotThrow(
                () -> service.validateHours(
                        new BigDecimal("24"))
        );
    }

    // TC03.3: More than 24 hours should be rejected
    @Test
    void testHoursAbove24() {

        assertThrows(
                InvalidTimesheetException.class,
                () -> service.validateHours(
                        new BigDecimal("24.5"))
        );
    }
}
