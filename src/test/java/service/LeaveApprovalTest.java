
package test.java.service;

import org.junit.jupiter.api.Test;

import entity.Employee;
import entity.Manager;
import entity.LeaveRequest;
import exception.UnauthorizedApprovalException;
import service.LeaveRequestService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LeaveApprovalTest {

    private final LeaveRequestService service =
            new LeaveRequestService();

    @Test
    void TC04_nonManagerCannotApproveLeave() {

        // Employee's actual manager
        Manager actualManager = new Manager();
        actualManager.setEmployeeID(101);

        // Another manager who is not responsible
        Manager otherManager = new Manager();
        otherManager.setEmployeeID(102);

        // Employee reporting to actualManager
        Employee employee = new Employee();
        employee.setEmployeeID(1);
        employee.setManager(actualManager);

        // Pending leave request
        LeaveRequest request = new LeaveRequest(
                1,
                employee,
                "Casual",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 17),
                "Pending"
        );

        // Verify unauthorized approval is rejected
        assertThrows(
                UnauthorizedApprovalException.class,
                () -> service.approveLeave(request, otherManager)
        );

        // Verify request remains pending
        assertEquals("Pending", request.getStatus());
    }
}
