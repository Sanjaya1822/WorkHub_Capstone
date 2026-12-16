package entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Manager extends Employee implements LeaveApprover {

    private List<Employee> directReports;

    // Default constructor
    public Manager() {
        super();
        directReports = new ArrayList<>();
    }

    // Parameterized constructor
    public Manager(int employeeID, String firstName, String lastName,
                   String email, Department department, Manager manager,
                   LocalDate hireDate, BigDecimal salary) {

        super(employeeID, firstName, lastName, email, department,
                manager, hireDate, salary);

        directReports = new ArrayList<>();
    }

    // Add a direct report
    public void addDirectReport(Employee employee) {
        if (!directReports.contains(employee)) {
            directReports.add(employee);
        }
    }

    // Remove a direct report
    public void removeDirectReport(Employee employee) {
        directReports.remove(employee);
    }

    // Get all direct reports
    public List<Employee> getDirectReports() {
        return new ArrayList<>(directReports);
    }

    // Approve leave only for a direct report
    @Override
    public void approveLeave(LeaveRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Leave request is required");
        }

        if (request.getEmployee().getManager() != this) {
            throw new IllegalArgumentException("Only the employee's manager can approve leave");
        }

        request.approve();
    }

    // Create a performance review for an employee
    public PerformanceReview conductReview(int reviewID, Employee employee,
                                           LocalDate reviewDate, int rating,
                                           String comments) {
        return new PerformanceReview(reviewID, employee, this,
                reviewDate, rating, comments);
    }

    @Override
    public String getRoleDescription() {
        return "Manager: " + getFullName();
    }
}