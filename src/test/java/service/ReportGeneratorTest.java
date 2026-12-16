
package test.java.service;

import entity.*;
import org.junit.jupiter.api.Test;
import service.ReportGenerator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ReportGeneratorTest {

    // TC09 - Test employees on leave today
    @Test
    void shouldReturnOnlyEmployeesOnApprovedLeaveToday() {

        Employee employee1 = new Employee();
        employee1.setEmployeeID(101);

        Employee employee2 = new Employee();
        employee2.setEmployeeID(102);

        LeaveRequest approved = employee1.requestLeave(
                1, "Casual",
                LocalDate.now().minusDays(1),
                LocalDate.now().plusDays(1)
        );

        approved.approve();

        LeaveRequest pending = employee2.requestLeave(
                2, "Sick",
                LocalDate.now(),
                LocalDate.now().plusDays(1)
        );

        List<LeaveRequest> requests =
                Arrays.asList(approved, pending);

        List<LeaveRequest> result =
                ReportGenerator.getEmployeesOnLeaveToday(requests);

        assertEquals(1, result.size());
        assertEquals("Approved", result.get(0).getStatus());
        assertEquals(101,
                result.get(0).getEmployee().getEmployeeID());
    }

    @Test
    void shouldReturnEmptyListWhenNoLeaveRequestsExist() {

        List<LeaveRequest> result =
                ReportGenerator.getEmployeesOnLeaveToday(
                        Collections.emptyList()
                );

        assertTrue(result.isEmpty());
    }

    // TC09 - Test pending leave approvals
    @Test
    void shouldReturnOnlyPendingRequestsFromDirectReports() {

        Manager manager = new Manager();
        manager.setEmployeeID(100);

        Employee employee1 = new Employee();
        employee1.setEmployeeID(101);
        employee1.setManager(manager);

        Employee employee2 = new Employee();
        employee2.setEmployeeID(102);

        LeaveRequest directReportRequest =
                employee1.requestLeave(
                        1, "Casual",
                        LocalDate.now(),
                        LocalDate.now().plusDays(2)
                );

        LeaveRequest otherEmployeeRequest =
                employee2.requestLeave(
                        2, "Sick",
                        LocalDate.now(),
                        LocalDate.now().plusDays(2)
                );

        LeaveRequest approvedRequest =
                employee1.requestLeave(
                        3, "Annual",
                        LocalDate.now(),
                        LocalDate.now().plusDays(2)
                );

        approvedRequest.approve();

        List<LeaveRequest> requests = Arrays.asList(
                directReportRequest,
                otherEmployeeRequest,
                approvedRequest
        );

        List<LeaveRequest> result =
                ReportGenerator.getPendingLeaveApprovals(
                        requests, manager
                );

        assertEquals(1, result.size());
        assertEquals(101,
                result.get(0).getEmployee().getEmployeeID());
        assertEquals("Pending", result.get(0).getStatus());
    }

    @Test
    void shouldReturnEmptyListWhenNoPendingRequestsExist() {

        Manager manager = new Manager();

        List<LeaveRequest> result =
                ReportGenerator.getPendingLeaveApprovals(
                        Collections.emptyList(), manager
                );

        assertTrue(result.isEmpty());
    }

    // TC09 - Test average overtime by department
    @Test
    void shouldCalculateAverageOvertimeByDepartment() {

        Department department = new Department(
                1, "IT", null
        );

        Employee employee1 = new Employee();
        employee1.setDepartment(department);

        Employee employee2 = new Employee();
        employee2.setDepartment(department);

        Timesheet timesheet1 = new Timesheet(
                1, employee1, LocalDate.now(),
                new BigDecimal("8"),
                new BigDecimal("2")
        );

        Timesheet timesheet2 = new Timesheet(
                2, employee2, LocalDate.now(),
                new BigDecimal("8"),
                new BigDecimal("3")
        );

        List<Timesheet> timesheets =
                Arrays.asList(timesheet1, timesheet2);

        Map<Integer, Department> deptLookup = new HashMap<>();
        deptLookup.put(1, department);

        Map<Department, BigDecimal> result =
                ReportGenerator.getAverageOvertimeByDepartment(
                        timesheets, deptLookup
                );

        assertEquals(1, result.size());

        assertEquals(
                0,
                new BigDecimal("2.50").compareTo(
                        result.get(department)
                )
        );
    }

    @Test
    void shouldReturnEmptyMapWhenNoTimesheetsExist() {

        Map<Department, BigDecimal> result =
                ReportGenerator.getAverageOvertimeByDepartment(
                        Collections.emptyList(),
                        Collections.emptyMap()
                );

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyMapWhenNoDepartmentMatches() {

        Department department = new Department(
                1, "IT", null
        );

        Employee employee = new Employee();
        employee.setDepartment(department);

        Timesheet timesheet = new Timesheet(
                1, employee, LocalDate.now(),
                new BigDecimal("8"),
                new BigDecimal("2")
        );

        Map<Department, BigDecimal> result =
                ReportGenerator.getAverageOvertimeByDepartment(
                        Collections.singletonList(timesheet),
                        Collections.emptyMap()
                );

        assertTrue(result.isEmpty());
    }
}
