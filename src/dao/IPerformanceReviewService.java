package dao;

import entity.PerformanceReview;
import java.util.List;

public interface IPerformanceReviewService {

    PerformanceReview getPerformanceReviewById(int performanceReviewId);

    List<PerformanceReview> getAllPerformanceReviews();

    void addPerformanceReview(PerformanceReview performanceReviewData);

    void updatePerformanceReview(PerformanceReview performanceReviewData);

    void deletePerformanceReview(int performanceReviewId);
}