
package test.java.service;

import dao.ILeaveRequestDAO;
import entity.Employee;
import entity.LeaveRequest;
import entity.Manager;
import exception.InsufficientLeaveBalanceException;
import exception.UnauthorizedApprovalException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.LeaveRequestService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LeaveApprovalServiceTest {

    private ILeaveRequestDAO leaveDAO;
    private LeaveRequestService service;

    @BeforeEach
    void setUp() {
        leaveDAO = mock(ILeaveRequestDAO.class);
        service = new LeaveRequestService(leaveDAO);
    }

    // Test 1: Successful approval and balance deduction
    @Test
    void shouldApproveLeaveAndDeductBalance() {

        Manager manager = new Manager();
        manager.setEmployeeID(100);

        Employee employee = new Employee();
        employee.setEmployeeID(101);
        employee.setManager(manager);

        LeaveRequest request = new LeaveRequest(
                1,
                employee,
                "Casual",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 17),
                "Pending"
        );

        when(leaveDAO.getLeaveBalance(101, "Casual"))
                .thenReturn(10);

        service.approveLeave(request, manager);

        // Check status
        assertEquals("Approved", request.getStatus());

        // Check DAO calls
        verify(leaveDAO, times(1))
                .getLeaveBalance(101, "Casual");

        verify(leaveDAO, times(1))
                .updateLeaveRequest(request);

        verify(leaveDAO, times(1))
                .deductLeaveBalance(101, "Casual", 3);
    }

    // Test 2: Insufficient balance
    @Test
    void shouldRejectApprovalWhenBalanceIsInsufficient() {

        Manager manager = new Manager();
        manager.setEmployeeID(100);

        Employee employee = new Employee();
        employee.setEmployeeID(101);
        employee.setManager(manager);

        LeaveRequest request = new LeaveRequest(
                2,
                employee,
                "Casual",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 17),
                "Pending"
        );

        when(leaveDAO.getLeaveBalance(101, "Casual"))
                .thenReturn(2);

        assertThrows(
                InsufficientLeaveBalanceException.class,
                () -> service.approveLeave(request, manager)
        );

        assertEquals("Pending", request.getStatus());

        verify(leaveDAO, never()).updateLeaveRequest(any());

        verify(leaveDAO, never()).deductLeaveBalance(
                anyInt(), anyString(), anyLong()
        );
    }

    // Test 3: Unauthorized manager
    @Test
    void shouldRejectUnauthorizedApproval() {

        Manager correctManager = new Manager();
        correctManager.setEmployeeID(100);

        Manager wrongManager = new Manager();
        wrongManager.setEmployeeID(200);

        Employee employee = new Employee();
        employee.setEmployeeID(101);
        employee.setManager(correctManager);

        LeaveRequest request = new LeaveRequest(
                3,
                employee,
                "Casual",
                LocalDate.now(),
                LocalDate.now().plusDays(1),
                "Pending"
        );

        assertThrows(
                UnauthorizedApprovalException.class,
                () -> service.approveLeave(request, wrongManager)
        );

        assertEquals("Pending", request.getStatus());

        // No DAO method should be called.
        verifyNoInteractions(leaveDAO);
    }
}
