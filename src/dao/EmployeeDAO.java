
package dao;

import entity.Employee;
import entity.Department;
import entity.Manager;
import entity.Plant;
import util.DBConnection;
import exception.EmployeeNotFoundException;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO implements IEmployeeDAO {

    private static final String SELECT_EMPLOYEE =
            "SELECT e.*, d.DepartmentName, d.PlantID, " +
            "p.PlantName, p.City, " +
            "m.FirstName AS ManagerFirstName, " +
            "m.LastName AS ManagerLastName, " +
            "m.Email AS ManagerEmail, " +
            "m.HireDate AS ManagerHireDate, " +
            "m.Salary AS ManagerSalary " +
            "FROM Employee e " +
            "LEFT JOIN Department d ON e.DepartmentID = d.DepartmentID " +
            "LEFT JOIN Plant p ON d.PlantID = p.PlantID " +
            "LEFT JOIN Employee m ON e.ManagerID = m.EmployeeID ";

    private Employee mapEmployee(ResultSet rs) throws SQLException {

        Department department = null;

        int departmentId = rs.getInt("DepartmentID");

        if (!rs.wasNull()) {

            int plantId = rs.getInt("PlantID");
            Plant plant = null;

            if (!rs.wasNull()) {
                plant = new Plant(
                        plantId,
                        rs.getString("PlantName"),
                        rs.getString("City")
                );
            }

            department = new Department(
                    departmentId,
                    rs.getString("DepartmentName"),
                    plant
            );
        }

        Manager manager = null;

        int managerId = rs.getInt("ManagerID");

        if (!rs.wasNull()) {
            manager = new Manager(
                    managerId,
                    rs.getString("ManagerFirstName"),
                    rs.getString("ManagerLastName"),
                    rs.getString("ManagerEmail"),
                    department,
                    null,
                    rs.getDate("ManagerHireDate") == null
                            ? LocalDate.now()
                            : rs.getDate("ManagerHireDate").toLocalDate(),
                    rs.getBigDecimal("ManagerSalary")
            );
        }

        return new Employee(
                rs.getInt("EmployeeID"),
                rs.getString("FirstName"),
                rs.getString("LastName"),
                rs.getString("Email"),
                department,
                manager,
                rs.getDate("HireDate") == null
                        ? LocalDate.now()
                        : rs.getDate("HireDate").toLocalDate(),
                rs.getBigDecimal("Salary")
        );
    }

    @Override
    public Employee getEmployeeById(int employeeId) {

        String sql = SELECT_EMPLOYEE + "WHERE e.EmployeeID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving employee", e);
        }

        throw new EmployeeNotFoundException("Employee not found: " + employeeId);
    }

    @Override
    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = SELECT_EMPLOYEE;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employees.add(mapEmployee(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving employees", e);
        }

        return employees;
    }

    @Override
    public void addEmployee(Employee employeeData) {

        if (employeeData == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        String sql = "INSERT INTO Employee " +
                "(FirstName, LastName, Email, DepartmentID, " +
                "ManagerID, HireDate, Salary) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employeeData.getFirstName());
            ps.setString(2, employeeData.getLastName());
            ps.setString(3, employeeData.getEmail());

            if (employeeData.getDepartment() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4,
                        employeeData.getDepartment().getDepartmentID());
            }

            if (employeeData.getManager() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5,
                        employeeData.getManager().getEmployeeID());
            }

            ps.setDate(6,
                    Date.valueOf(employeeData.getHireDate()));

            ps.setBigDecimal(7, employeeData.getSalary());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding employee", e);
        }
    }

    @Override
    public void updateEmployee(Employee employeeData) {

        if (employeeData == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        String sql = "UPDATE Employee SET FirstName=?, LastName=?, " +
                "Email=?, DepartmentID=?, ManagerID=?, " +
                "HireDate=?, Salary=? WHERE EmployeeID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employeeData.getFirstName());
            ps.setString(2, employeeData.getLastName());
            ps.setString(3, employeeData.getEmail());

            if (employeeData.getDepartment() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4,
                        employeeData.getDepartment().getDepartmentID());
            }

            if (employeeData.getManager() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5,
                        employeeData.getManager().getEmployeeID());
            }

            ps.setDate(6,
                    Date.valueOf(employeeData.getHireDate()));

            ps.setBigDecimal(7, employeeData.getSalary());
            ps.setInt(8, employeeData.getEmployeeID());

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Employee not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating employee", e);
        }
    }

    @Override
    public void deleteEmployee(int employeeId) {

        String sql = "DELETE FROM Employee WHERE EmployeeID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Employee not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting employee", e);
        }
    }
}
