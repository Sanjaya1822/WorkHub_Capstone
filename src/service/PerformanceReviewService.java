
package service;

import dao.IPerformanceReviewDAO;
import dao.PerformanceReviewDAO;
import dao.IPerformanceReviewService;
import entity.PerformanceReview;
import exception.DuplicateReviewException;

import java.util.List;

public class PerformanceReviewService
        implements IPerformanceReviewService {

    private final IPerformanceReviewDAO reviewDAO;

    // Default constructor for normal application usage
    public PerformanceReviewService() {
        this.reviewDAO = new PerformanceReviewDAO();
    }

    // Constructor for Mockito testing
    public PerformanceReviewService(IPerformanceReviewDAO reviewDAO) {
        if (reviewDAO == null) {
            throw new IllegalArgumentException("DAO cannot be null");
        }
        this.reviewDAO = reviewDAO;
    }

    @Override
    public PerformanceReview getPerformanceReviewById(int id) {
        return reviewDAO.getPerformanceReviewById(id);
    }

    @Override
    public List<PerformanceReview> getAllPerformanceReviews() {
        return reviewDAO.getAllPerformanceReviews();
    }

    @Override
    public void addPerformanceReview(PerformanceReview review) {

        if (review == null) {
            throw new IllegalArgumentException(
                    "Performance review cannot be null");
        }

        int employeeId = review.getEmployee().getEmployeeID();
        int month = review.getReviewDate().getMonthValue();
        int year = review.getReviewDate().getYear();

        boolean duplicate = reviewDAO.existsForEmployeeInMonth(
                employeeId, month, year);

        if (duplicate) {
            throw new DuplicateReviewException(
                    "Employee already has a review in this month");
        }

        reviewDAO.addPerformanceReview(review);

        System.out.println("Performance review added successfully!");
    }

    @Override
    public void updatePerformanceReview(PerformanceReview review) {
        if (review == null) {
            throw new IllegalArgumentException(
                    "Performance review cannot be null");
        }

        reviewDAO.updatePerformanceReview(review);
    }

    @Override
    public void deletePerformanceReview(int id) {
        reviewDAO.deletePerformanceReview(id);
    }
}
