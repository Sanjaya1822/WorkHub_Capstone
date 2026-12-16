package entity;

import java.util.ArrayList;
import java.util.List;

public class Department {

    private int departmentID;
    private String departmentName;
    private Plant plant;
    private List<Employee> employees;

    // Default constructor
    public Department() {
        departmentID = 0;
        departmentName = "Unassigned";
        plant = null;
        employees = new ArrayList<>();
    }

    // Parameterized constructor
    public Department(int departmentID, String departmentName, Plant plant) {
        setDepartmentID(departmentID);
        setDepartmentName(departmentName);
        this.plant = plant;
        employees = new ArrayList<>();
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(int departmentID) {
        if (departmentID < 0) {
            throw new IllegalArgumentException("Department ID cannot be negative");
        }
        this.departmentID = departmentID;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department name is required");
        }
        this.departmentName = departmentName;
    }

    public Plant getPlant() {
        return plant;
    }

    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    // Add an employee to this department
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    // Return the number of employees
    public int headcount() {
        return employees.size();
    }

    @Override
    public String toString() {
        return "Department ID: " + departmentID
                + "\nDepartment Name: " + departmentName
                + "\nHeadcount: " + headcount();
    }
}
