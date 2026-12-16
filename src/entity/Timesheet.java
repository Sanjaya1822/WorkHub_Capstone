package entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Timesheet {

    private int timesheetID;
    private Employee employee;
    private LocalDate workDate;
    private BigDecimal hoursWorked;
    private BigDecimal overtimeHours;

    // Default constructor
    public Timesheet() {
        timesheetID = 0;
        employee = new Employee();
        workDate = LocalDate.now();
        hoursWorked = BigDecimal.ZERO;
        overtimeHours = BigDecimal.ZERO;
    }

    // Parameterized constructor
    public Timesheet(int timesheetID, Employee employee, LocalDate workDate,
                     BigDecimal hoursWorked, BigDecimal overtimeHours) {
        setTimesheetID(timesheetID);
        setEmployee(employee);
        setWorkDate(workDate);
        setHoursWorked(hoursWorked);
        setOvertimeHours(overtimeHours);
    }

    public int getTimesheetID() {
        return timesheetID;
    }

    public void setTimesheetID(int timesheetID) {
        if (timesheetID < 0) {
            throw new IllegalArgumentException("Timesheet ID cannot be negative");
        }
        this.timesheetID = timesheetID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee is required");
        }
        this.employee = employee;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        if (workDate == null) {
            throw new IllegalArgumentException("Work date is required");
        }
        this.workDate = workDate;
    }

    public BigDecimal getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(BigDecimal hoursWorked) {
        if (hoursWorked == null
                || hoursWorked.compareTo(BigDecimal.ZERO) < 0
                || hoursWorked.compareTo(new BigDecimal("24")) > 0) {
            throw new IllegalArgumentException("Hours must be between 0 and 24");
        }
        this.hoursWorked = hoursWorked;
    }

    public BigDecimal getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        if (overtimeHours == null
                || overtimeHours.compareTo(BigDecimal.ZERO) < 0
                || overtimeHours.compareTo(new BigDecimal("24")) > 0) {
            throw new IllegalArgumentException("Overtime must be between 0 and 24");
        }
        this.overtimeHours = overtimeHours;
    }

    public void validateHours() {
        if (hoursWorked.compareTo(new BigDecimal("24")) > 0) {
            throw new IllegalArgumentException("Hours cannot exceed 24");
        }
    }

    @Override
    public String toString() {
        return "Timesheet ID: " + timesheetID
                + "\nEmployee: " + employee.getFullName()
                + "\nHours Worked: " + hoursWorked
                + "\nOvertime Hours: " + overtimeHours;
    }
}
