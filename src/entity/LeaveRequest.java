
package entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import exception.InvalidLeaveRequestException;

public class LeaveRequest {

    private int leaveID;
    private Employee employee;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    // Default constructor
    public LeaveRequest() {
        leaveID = 0;
        employee = new Employee();
        leaveType = "Casual";
        startDate = LocalDate.now();
        endDate = LocalDate.now();
        status = "Pending";
    }

    // Parameterized constructor
    public LeaveRequest(int leaveID, Employee employee,
                        String leaveType, LocalDate startDate,
                        LocalDate endDate, String status) {

        setLeaveID(leaveID);
        setEmployee(employee);
        setLeaveType(leaveType);
        setDates(startDate, endDate);
        setStatus(status);
    }

    public int getLeaveID() {
        return leaveID;
    }

    public void setLeaveID(int leaveID) {
        if (leaveID < 0) {
            throw new IllegalArgumentException(
                    "Leave ID cannot be negative");
        }
        this.leaveID = leaveID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException(
                    "Employee is required");
        }
        this.employee = employee;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) {
        if (leaveType == null || leaveType.isBlank()) {
            throw new IllegalArgumentException(
                    "Leave type is required");
        }
        this.leaveType = leaveType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    // Validate leave dates
    public void setDates(LocalDate startDate, LocalDate endDate) {

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException(
                    "Leave dates are required");
        }

        if (endDate.isBefore(startDate)) {
            throw new InvalidLeaveRequestException(
                    "End date cannot be before start date");
        }

        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status is required");
        }

        if (!status.equalsIgnoreCase("Pending")
                && !status.equalsIgnoreCase("Approved")
                && !status.equalsIgnoreCase("Rejected")) {

            throw new IllegalArgumentException(
                    "Invalid leave status");
        }

        this.status = status.substring(0, 1).toUpperCase()
                + status.substring(1).toLowerCase();
    }

    public void approve() {
        if (!status.equals("Pending")) {
            throw new IllegalStateException(
                    "Only pending leave can be approved");
        }
        status = "Approved";
    }

    public void reject() {
        if (!status.equals("Pending")) {
            throw new IllegalStateException(
                    "Only pending leave can be rejected");
        }
        status = "Rejected";
    }

    // Calculate leave days including start and end dates
    public long calculateDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    // Check overlapping approved leave
    public void checkApprovedOverlap(List<LeaveRequest> oldRequests) {

        for (LeaveRequest oldRequest : oldRequests) {

            if (oldRequest.getEmployee().getEmployeeID()
                    == employee.getEmployeeID()

                    && oldRequest.getStatus()
                            .equalsIgnoreCase("Approved")

                    && !endDate.isBefore(oldRequest.getStartDate())

                    && !startDate.isAfter(oldRequest.getEndDate())) {

                throw new InvalidLeaveRequestException(
                        "Leave overlaps an already-approved leave");
            }
        }
    }

    @Override
    public String toString() {
        return "Leave ID: " + leaveID
                + "\nEmployee: " + employee.getFullName()
                + "\nLeave Type: " + leaveType
                + "\nStart Date: " + startDate
                + "\nEnd Date: " + endDate
                + "\nStatus: " + status;
    }
}
