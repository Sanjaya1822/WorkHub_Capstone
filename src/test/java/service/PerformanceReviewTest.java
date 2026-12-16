
package entity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PerformanceReviewTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 6})
    void shouldRejectInvalidRatings(int rating) {
        PerformanceReview review = new PerformanceReview();

        assertThrows(
            IllegalArgumentException.class,
            () -> review.setRating(rating)
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5})
    void shouldAcceptValidRatings(int rating) {
        PerformanceReview review = new PerformanceReview();

        assertDoesNotThrow(() -> review.setRating(rating));
    }
}
