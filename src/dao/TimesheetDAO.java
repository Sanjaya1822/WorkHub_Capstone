
package dao;

import entity.Employee;
import entity.Timesheet;
import util.DBConnection;
import exception.InvalidTimesheetException;
import java.math.BigDecimal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimesheetDAO implements ITimesheetDAO {

    private Timesheet mapTimesheet(ResultSet rs)
        throws SQLException {

        Employee employee = new Employee();

        employee.setEmployeeID(rs.getInt("EmployeeID"));
        employee.setFirstName(rs.getString("FirstName"));
        employee.setLastName(rs.getString("LastName"));

        return new Timesheet(
                rs.getInt("TimesheetID"),
                employee,
                rs.getDate("WorkDate").toLocalDate(),
                rs.getBigDecimal("HoursWorked"),
                rs.getBigDecimal("OvertimeHours")
        );
    }
    

    @Override
    public Timesheet getTimesheetById(int timesheetID) {

       String sql =
        "SELECT t.*, e.FirstName, e.LastName " +
        "FROM Timesheet t " +
        "JOIN Employee e ON t.EmployeeID = e.EmployeeID " +
        "WHERE t.TimesheetID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, timesheetID);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapTimesheet(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch timesheet", e);
        }

        throw new RuntimeException("Timesheet not found");
    }

    @Override
    public List<Timesheet> getAllTimesheets() {

        List<Timesheet> timesheets = new ArrayList<>();

       String sql =
        "SELECT t.*, e.FirstName, e.LastName " +
        "FROM Timesheet t " +
        "JOIN Employee e ON t.EmployeeID = e.EmployeeID";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                timesheets.add(mapTimesheet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch timesheets", e);
        }

        return timesheets;
    }

    @Override
    public void addTimesheet(Timesheet timesheetData) {

        if (timesheetData == null) {
            throw new IllegalArgumentException(
                    "Timesheet cannot be null"
            );
        }
        String sql =
                "INSERT INTO Timesheet " +
                "(EmployeeID, WorkDate, HoursWorked, OvertimeHours) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(
                    1,
                    timesheetData.getEmployee().getEmployeeID()
            );

            ps.setDate(
                    2,
                    java.sql.Date.valueOf(timesheetData.getWorkDate())
            );

            ps.setBigDecimal(3, timesheetData.getHoursWorked());
            ps.setBigDecimal(4, timesheetData.getOvertimeHours());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to add timesheet", e);
        }
    }

    @Override
    public void updateTimesheet(Timesheet timesheetData) {

        if (timesheetData == null) {
            throw new IllegalArgumentException(
                    "Timesheet cannot be null"
            );
        }
        String sql =
                "UPDATE Timesheet SET EmployeeID=?, WorkDate=?, " +
                "HoursWorked=?, OvertimeHours=? WHERE TimesheetID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(
                    1,
                    timesheetData.getEmployee().getEmployeeID()
            );

            ps.setDate(
                    2,
                    java.sql.Date.valueOf(timesheetData.getWorkDate())
            );

            ps.setBigDecimal(3, timesheetData.getHoursWorked());
            ps.setBigDecimal(4, timesheetData.getOvertimeHours());
            ps.setInt(5, timesheetData.getTimesheetID());

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Timesheet not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update timesheet", e);
        }
    }

    @Override
    public void deleteTimesheet(int timesheetID) {

        String sql =
                "DELETE FROM Timesheet WHERE TimesheetID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, timesheetID);

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Timesheet not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete timesheet", e);
        }
    }
}
