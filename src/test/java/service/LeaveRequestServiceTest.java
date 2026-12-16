package test.java.service;

import org.junit.jupiter.api.Test;
import exception.InsufficientLeaveBalanceException;

import static org.junit.jupiter.api.Assertions.*;

import service.LeaveRequestService;

class LeaveRequestServiceTest {

    private final LeaveRequestService service =
            new LeaveRequestService();

    @Test
    void testLeaveWithinBalance() {
        assertDoesNotThrow(
            () -> service.checkSufficientBalance(5, 10)
        );
    }

    @Test
    void testLeaveExactlyEqualToBalance() {
        assertDoesNotThrow(
            () -> service.checkSufficientBalance(5, 5)
        );
    }

    @Test
    void testLeaveExceedsBalance() {
        assertThrows(
            InsufficientLeaveBalanceException.class,
            () -> service.checkSufficientBalance(8, 5)
        );
    }
  
}
