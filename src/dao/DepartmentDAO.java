
package dao;

import entity.Department;
import entity.Employee;
import entity.Plant;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO implements IDepartmentDAO {

    private Department mapDepartment(ResultSet rs) throws SQLException {

        Plant plant = null;

        int plantId = rs.getInt("PlantID");

        if (!rs.wasNull()) {
            plant = new Plant(
                    plantId,
                    rs.getString("PlantName"),
                    rs.getString("City")
            );
        }

        Department department = new Department(
                rs.getInt("DepartmentID"),
                rs.getString("DepartmentName"),
                plant
        );

        int headcount = rs.getInt("Headcount");

        for (int i = 0; i < headcount; i++) {
            department.addEmployee(new Employee());
        }

        return department;
}

    private static final String SELECT_DEPARTMENT =
        "SELECT d.DepartmentID, d.DepartmentName, d.PlantID, " +
        "p.PlantName, p.City, " +
        "COUNT(e.EmployeeID) AS Headcount " +
        "FROM Department d " +
        "LEFT JOIN Plant p ON d.PlantID = p.PlantID " +
        "LEFT JOIN Employee e ON d.DepartmentID = e.DepartmentID " +
        "GROUP BY d.DepartmentID, d.DepartmentName, d.PlantID, " +
        "p.PlantName, p.City ";

    @Override
    public Department getDepartmentById(int departmentId) {

        String sql = SELECT_DEPARTMENT +
                "WHERE d.DepartmentID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapDepartment(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving department", e);
        }

        throw new RuntimeException("Department not found: " + departmentId);
    }

    @Override
    public List<Department> getAllDepartments() {

        List<Department> departments = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(SELECT_DEPARTMENT);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                departments.add(mapDepartment(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving departments", e);
        }

        return departments;
    }

    @Override
    public void addDepartment(Department departmentData) {

        if (departmentData == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }

        String sql = "INSERT INTO Department " +
                "(DepartmentName, PlantID) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, departmentData.getDepartmentName());

            if (departmentData.getPlant() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, departmentData.getPlant().getPlantID());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding department", e);
        }
    }

    @Override
    public void updateDepartment(Department departmentData) {

        if (departmentData == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }

        String sql = "UPDATE Department SET DepartmentName=?, " +
                "PlantID=? WHERE DepartmentID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, departmentData.getDepartmentName());

            if (departmentData.getPlant() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, departmentData.getPlant().getPlantID());
            }

            ps.setInt(3, departmentData.getDepartmentID());

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Department not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating department", e);
        }
    }

    @Override
    public void deleteDepartment(int departmentId) {

        String sql = "DELETE FROM Department WHERE DepartmentID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Department not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting department", e);
        }
    }
}
