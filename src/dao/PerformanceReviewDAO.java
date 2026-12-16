
package dao;

import entity.Employee;
import entity.PerformanceReview;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PerformanceReviewDAO implements IPerformanceReviewDAO {

    private PerformanceReview mapReview(ResultSet rs)
        throws SQLException {

        Employee employee = new Employee();
        employee.setEmployeeID(rs.getInt("EmployeeID"));
        employee.setFirstName(rs.getString("EmployeeFirstName"));
        employee.setLastName(rs.getString("EmployeeLastName"));

        Employee reviewer = new Employee();
        reviewer.setEmployeeID(rs.getInt("ReviewerID"));
        reviewer.setFirstName(rs.getString("ReviewerFirstName"));
        reviewer.setLastName(rs.getString("ReviewerLastName"));

        return new PerformanceReview(
                rs.getInt("ReviewID"),
                employee,
                reviewer,
                rs.getDate("ReviewDate").toLocalDate(),
                rs.getInt("Rating"),
                rs.getString("Comments")
        );
    }
    @Override
    public PerformanceReview getPerformanceReviewById(int id) {

        String sql = "SELECT pr.*, " +
        "e.FirstName AS EmployeeFirstName, " +
        "e.LastName AS EmployeeLastName, " +
        "r.FirstName AS ReviewerFirstName, " +
        "r.LastName AS ReviewerLastName " +
        "FROM PerformanceReview pr " +
        "JOIN Employee e ON pr.EmployeeID = e.EmployeeID " +
        "JOIN Employee r ON pr.ReviewerID = r.EmployeeID " +
        "WHERE pr.ReviewID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapReview(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch performance review", e);
        }

        throw new RuntimeException("Performance review not found");
    }

    @Override
    public List<PerformanceReview> getAllPerformanceReviews() {

        List<PerformanceReview> reviews = new ArrayList<>();
        String sql = "SELECT pr.*, " +
        "e.FirstName AS EmployeeFirstName, " +
        "e.LastName AS EmployeeLastName, " +
        "r.FirstName AS ReviewerFirstName, " +
        "r.LastName AS ReviewerLastName " +
        "FROM PerformanceReview pr " +
        "JOIN Employee e ON pr.EmployeeID = e.EmployeeID " +
        "JOIN Employee r ON pr.ReviewerID = r.EmployeeID";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reviews.add(mapReview(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch performance reviews", e);
        }

        return reviews;
    }

    @Override
    public void addPerformanceReview(PerformanceReview review) {

        String sql = "INSERT INTO PerformanceReview " +
                "(EmployeeID, ReviewerID, ReviewDate, Rating, Comments) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getEmployee().getEmployeeID());
            ps.setInt(2, review.getReviewer().getEmployeeID());
            ps.setDate(3, Date.valueOf(review.getReviewDate()));
            ps.setInt(4, review.getRating());
            ps.setString(5, review.getComments());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to add performance review", e);
        }
    }

    @Override
    public void updatePerformanceReview(PerformanceReview review) {

        String sql = "UPDATE PerformanceReview SET EmployeeID=?, " +
                "ReviewerID=?, ReviewDate=?, Rating=?, Comments=? " +
                "WHERE ReviewID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getEmployee().getEmployeeID());
            ps.setInt(2, review.getReviewer().getEmployeeID());
            ps.setDate(3, Date.valueOf(review.getReviewDate()));
            ps.setInt(4, review.getRating());
            ps.setString(5, review.getComments());
            ps.setInt(6, review.getReviewID());

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Performance review not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update performance review", e);
        }
    }

    @Override
    public void deletePerformanceReview(int id) {

        String sql = "DELETE FROM PerformanceReview WHERE ReviewID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Performance review not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete performance review", e);
        }
    }

    @Override
    public boolean existsForEmployeeInMonth(
            int employeeId, int month, int year) {

        String sql = "SELECT COUNT(*) FROM PerformanceReview " +
                "WHERE EmployeeID=? AND MONTH(ReviewDate)=? " +
                "AND YEAR(ReviewDate)=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to check duplicate review", e);
        }
    }
}
