
package dao;

import entity.PerformanceReview;
import java.util.List;

public interface IPerformanceReviewDAO {

    PerformanceReview getPerformanceReviewById(int id);

    List<PerformanceReview> getAllPerformanceReviews();

    void addPerformanceReview(PerformanceReview review);

    void updatePerformanceReview(PerformanceReview review);

    void deletePerformanceReview(int id);

    boolean existsForEmployeeInMonth(
            int employeeId, int month, int year);
}
