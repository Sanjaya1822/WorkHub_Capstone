package entity;

import exception.InvalidLeaveRequestException;
import org.junit.jupiter.api.Test;

import entity.Employee;
import entity.LeaveRequest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LeaveRequestTest {

    private Employee employee(int id) {
        Employee employee = new Employee();
        employee.setEmployeeID(id);
        return employee;
    }

    @Test
    void TC01_endDateBeforeStartDate_throwsInvalidLeaveRequestException() {
        LeaveRequest request = new LeaveRequest();

        InvalidLeaveRequestException exception = assertThrows(
                InvalidLeaveRequestException.class,
                () -> request.setDates(
                        LocalDate.of(2026, 12, 20),
                        LocalDate.of(2026, 12, 15)
                )
        );

        assertEquals("End date cannot be before start date", exception.getMessage());
    }

    @Test
    void TC01_overlappingApprovedLeaveForSameEmployee_throwsException() {
        Employee employee = employee(101);

        LeaveRequest existingApprovedLeave = new LeaveRequest(
                1,
                employee,
                "Casual",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 18),
                "Approved"
        );

        LeaveRequest newRequest = new LeaveRequest(
                2,
                employee(101), // Separate object representing the same employee ID
                "Sick",
                LocalDate.of(2026, 12, 17),
                LocalDate.of(2026, 12, 20),
                "Pending"
        );

        InvalidLeaveRequestException exception = assertThrows(
                InvalidLeaveRequestException.class,
                () -> newRequest.checkApprovedOverlap(List.of(existingApprovedLeave))
        );

        assertEquals("Leave overlaps an already-approved leave", exception.getMessage());
    }

    @Test
    void TC01_nonOverlappingDates_areAccepted() {
        Employee employee = employee(101);

        LeaveRequest existingApprovedLeave = new LeaveRequest(
                1,
                employee,
                "Casual",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 18),
                "Approved"
        );

        LeaveRequest newRequest = new LeaveRequest(
                2,
                employee(101),
                "Sick",
                LocalDate.of(2026, 12, 19),
                LocalDate.of(2026, 12, 20),
                "Pending"
        );

        assertDoesNotThrow(
                () -> newRequest.checkApprovedOverlap(List.of(existingApprovedLeave))
        );
    }
}
