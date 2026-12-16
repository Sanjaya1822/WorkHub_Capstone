package entity;

import java.math.BigDecimal;

public class PayrollRecord {

    private int payrollID;
    private Employee employee;
    private BigDecimal grossPay;
    private BigDecimal deductions;
    private BigDecimal netPay;

    // Default constructor
    public PayrollRecord() {
        payrollID = 0;
        employee = new Employee();
        grossPay = BigDecimal.ZERO;
        deductions = BigDecimal.ZERO;
        netPay = BigDecimal.ZERO;
    }

    // Parameterized constructor
    public PayrollRecord(int payrollID, Employee employee,
                         BigDecimal grossPay, BigDecimal deductions) {
        setPayrollID(payrollID);
        setEmployee(employee);
        setGrossPay(grossPay);
        setDeductions(deductions);
        calculateNetPay();
    }

    public int getPayrollID() {
        return payrollID;
    }

    public void setPayrollID(int payrollID) {
        if (payrollID < 0) {
            throw new IllegalArgumentException("Payroll ID cannot be negative");
        }
        this.payrollID = payrollID;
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

    public BigDecimal getGrossPay() {
        return grossPay;
    }

    public void setGrossPay(BigDecimal grossPay) {
        if (grossPay == null || grossPay.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Gross pay cannot be negative");
        }
        this.grossPay = grossPay;
    }

    public BigDecimal getDeductions() {
        return deductions;
    }

    public void setDeductions(BigDecimal deductions) {
        if (deductions == null || deductions.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Deductions cannot be negative");
        }
        this.deductions = deductions;
    }

    public BigDecimal getNetPay() {
        return netPay;
    }

    // Net Pay = Gross Pay - Deductions
    public BigDecimal calculateNetPay() {
        if (deductions.compareTo(grossPay) > 0) {
            throw new IllegalArgumentException("Deductions cannot exceed gross pay");
        }

        netPay = grossPay.subtract(deductions);
        return netPay;
    }

    @Override
    public String toString() {
        return "Payroll ID: " + payrollID
                + "\nEmployee: " + employee.getFullName()
                + "\nGross Pay: " + grossPay
                + "\nDeductions: " + deductions
                + "\nNet Pay: " + netPay;
    }
}
