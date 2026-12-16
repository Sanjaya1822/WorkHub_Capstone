package entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import exception.CircularReportingException;
import java.util.HashSet;
import java.util.Set;
public class Employee extends Person implements LeaveRequestable {

    private int employeeID;
    private String email;
    private Department department;
    private Manager manager;
    private LocalDate hireDate;
    private BigDecimal salary;

    // Default constructor
    public Employee() {
        super();
        employeeID = 0;
        email = "unknown@workhub.com";
        department = null;
        manager = null;
        hireDate = LocalDate.now();
        salary = BigDecimal.ZERO;
    }

    // Parameterized constructor
    public Employee(int employeeID, String firstName, String lastName,
                    String email, Department department, Manager manager,
                    LocalDate hireDate, BigDecimal salary) {

        super(firstName, lastName);

        setEmployeeID(employeeID);
        setEmail(email);
        setDepartment(department);
        setHireDate(hireDate);
        setSalary(salary);

        setManager(manager);
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        if (employeeID < 0) {
            throw new IllegalArgumentException("Employee ID cannot be negative");
        }
        this.employeeID = employeeID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Enter a valid email");
        }
        this.email = email;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.removeEmployee(this);
        }

        this.department = department;

        if (department != null) {
            department.addEmployee(this);
        }
    }

    public Manager getManager() {
        return manager;
    }

    
    public void setManager(Manager manager) {

        // No employee can be their own manager.
        if (manager == this) {
            throw new CircularReportingException(
                "Employee cannot be their own manager"
            );
        }

        // Check whether assigning this manager creates a cycle.
        Set<Employee> visited = new HashSet<>();
        Employee current = manager;

        while (current != null) {

            // Prevent infinite traversal if an existing cycle is present.
            if (!visited.add(current)) {
                throw new CircularReportingException(
                    "Existing circular reporting relationship detected"
                );
            }

            // The proposed manager chain must not lead back to this employee.
            if (current == this) {
                throw new CircularReportingException(
                    "Circular reporting relationship is not allowed"
                );
            }

            current = current.getManager();
        }

        // Update relationships only after validation succeeds.
        if (this.manager != null) {
            this.manager.removeDirectReport(this);
        }

        this.manager = manager;

        if (manager != null) {
            manager.addDirectReport(this);
        }
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        if (hireDate == null) {
            throw new IllegalArgumentException("Hire date is required");
        }
        this.hireDate = hireDate;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        if (salary == null || salary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Salary must be non-negative");
        }
        this.salary = salary;
    }

    @Override
    public LeaveRequest requestLeave(int leaveID, String leaveType,
                                    LocalDate startDate, LocalDate endDate) {
        return new LeaveRequest(leaveID, this, leaveType,
                startDate, endDate, "Pending");
    }

    @Override
    public String getRoleDescription() {
        return "Employee: " + getFullName();
    }

    @Override
    public String toString() {
        return employeeID + " - " + getFullName() + " - " + email;
    }
}