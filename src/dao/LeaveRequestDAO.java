
package dao;

import entity.LeaveRequest;
import entity.Employee;
import java.util.ArrayList;
import java.util.List;
import exception.InsufficientLeaveBalanceException;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LeaveRequestDAO implements ILeaveRequestDAO {

    // 1. Get remaining leave balance
    @Override
    public int getLeaveBalance(int employeeId, String leaveType) {

        String sql = "SELECT RemainingDays FROM LeaveBalance " +
                     "WHERE EmployeeID = ? AND LeaveType = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ps.setString(2, leaveType);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("RemainingDays");
                }
            }

            throw new IllegalArgumentException(
                    "Leave balance not found for employee: " + employeeId
            );

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error retrieving leave balance", e
            );
        }
    }

    // 2. Update leave request
    @Override
    public void updateLeaveRequest(LeaveRequest request) {

        String sql = "UPDATE LeaveRequest SET EmployeeID=?, " +
                     "LeaveType=?, StartDate=?, EndDate=?, Status=? " +
                     "WHERE LeaveID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, request.getEmployee().getEmployeeID());
            ps.setString(2, request.getLeaveType());
            ps.setDate(3, Date.valueOf(request.getStartDate()));
            ps.setDate(4, Date.valueOf(request.getEndDate()));
            ps.setString(5, request.getStatus());
            ps.setInt(6, request.getLeaveID());

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Leave request not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error updating leave request", e
            );
        }
    }

    // 3. Deduct leave balance
    @Override
    public void deductLeaveBalance(
            int employeeId, String leaveType, long days) {

        String sql = "UPDATE LeaveBalance " +
                     "SET RemainingDays = RemainingDays - ? " +
                     "WHERE EmployeeID = ? " +
                     "AND LeaveType = ? " +
                     "AND RemainingDays >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, days);
            ps.setInt(2, employeeId);
            ps.setString(3, leaveType);
            ps.setLong(4, days);

            if (ps.executeUpdate() == 0) {
                throw new InsufficientLeaveBalanceException(
                        "Insufficient leave balance for employee: "
                                + employeeId
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error deducting leave balance", e
            );
        }
    }


    // CRUD persistence operations moved from LeaveRequestService.
    private LeaveRequest mapLeaveRequest(ResultSet rs)
            throws SQLException {
    
            Employee employee = new Employee();
    
            employee.setEmployeeID(rs.getInt("EmployeeID"));
            employee.setFirstName(rs.getString("FirstName"));
            employee.setLastName(rs.getString("LastName"));
    
            return new LeaveRequest(
                    rs.getInt("LeaveID"),
                    employee,
                    rs.getString("LeaveType"),
                    rs.getDate("StartDate").toLocalDate(),
                    rs.getDate("EndDate").toLocalDate(),
                    rs.getString("Status")
            );
        }

    public LeaveRequest getLeaveRequestById(int leaveRequestId) {
    
            String sql =  "SELECT lr.*, e.FirstName, e.LastName " +
                 "FROM LeaveRequest lr " +
                 "JOIN Employee e ON lr.EmployeeID = e.EmployeeID " +
                 "WHERE lr.LeaveID = ?";
    
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
    
                ps.setInt(1, leaveRequestId);
    
                try (ResultSet rs = ps.executeQuery()) {
    
                    if (rs.next()) {
                        return mapLeaveRequest(rs);
                    }
                }
    
            } catch (SQLException e) {
                throw new RuntimeException("Error retrieving leave request", e);
            }
    
            throw new RuntimeException(
                    "Leave request not found: " + leaveRequestId);
        }

    public List<LeaveRequest> getAllLeaveRequests() {
    
            List<LeaveRequest> requests = new ArrayList<>();
    
            String sql = "SELECT lr.*, e.FirstName, e.LastName " +
                 "FROM LeaveRequest lr " +
                 "JOIN Employee e ON lr.EmployeeID = e.EmployeeID";
    
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
    
                while (rs.next()) {
                    requests.add(mapLeaveRequest(rs));
                }
    
            } catch (SQLException e) {
                throw new RuntimeException("Error retrieving leave requests", e);
            }
    
            return requests;
        }

    public void addLeaveRequest(LeaveRequest leaveRequestData) {
    
            if (leaveRequestData == null) {
                throw new IllegalArgumentException(
                        "Leave request cannot be null");
            }
            String sql = "INSERT INTO LeaveRequest " +
                    "(EmployeeID, LeaveType, StartDate, EndDate, Status) " +
                    "VALUES (?, ?, ?, ?, ?)";
    
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
    
                ps.setInt(1,
                        leaveRequestData.getEmployee().getEmployeeID());
    
                ps.setString(2, leaveRequestData.getLeaveType());
    
                ps.setDate(3,
                        Date.valueOf(leaveRequestData.getStartDate()));
    
                ps.setDate(4,
                        Date.valueOf(leaveRequestData.getEndDate()));
    
                ps.setString(5, leaveRequestData.getStatus());
    
                ps.executeUpdate();
    
            } catch (SQLException e) {
                throw new RuntimeException("Error adding leave request", e);
            }
        }

    public void deleteLeaveRequest(int leaveRequestId) {
    
            String sql = "DELETE FROM LeaveRequest WHERE LeaveID=?";
    
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
    
                ps.setInt(1, leaveRequestId);
    
                if (ps.executeUpdate() == 0) {
                    throw new RuntimeException("Leave request not found");
                }
    
            } catch (SQLException e) {
                throw new RuntimeException("Error deleting leave request", e);
            }
        }
}
