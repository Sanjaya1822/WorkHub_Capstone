
package test.java.service;

import dao.IPerformanceReviewDAO;
import entity.Employee;
import entity.PerformanceReview;
import exception.DuplicateReviewException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.PerformanceReviewService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PerformanceReviewServiceTest {

    private IPerformanceReviewDAO reviewDAO;
    private PerformanceReviewService service;

    @BeforeEach
    void setUp() {
        reviewDAO = mock(IPerformanceReviewDAO.class);
        service = new PerformanceReviewService(reviewDAO);
    }

    private PerformanceReview createReview(
            int employeeId, LocalDate date) {

        Employee employee = new Employee();
        employee.setEmployeeID(employeeId);

        Employee reviewer = new Employee();
        reviewer.setEmployeeID(200);

        return new PerformanceReview(
                0, employee, reviewer, date, 4, "Good performance"
        );
    }

    @Test
    void shouldRejectDuplicateReviewInSameMonth() {

        PerformanceReview review = createReview(
                101, LocalDate.of(2026, 12, 20));

        when(reviewDAO.existsForEmployeeInMonth(101, 12, 2026))
                .thenReturn(true);

        assertThrows(
                DuplicateReviewException.class,
                () -> service.addPerformanceReview(review)
        );

        verify(reviewDAO, never()).addPerformanceReview(any());
    }

    @Test
    void shouldAcceptFirstReviewInMonth() {

        PerformanceReview review = createReview(
                101, LocalDate.of(2026, 12, 5));

        when(reviewDAO.existsForEmployeeInMonth(101, 12, 2026))
                .thenReturn(false);

        assertDoesNotThrow(
                () -> service.addPerformanceReview(review)
        );

        verify(reviewDAO, times(1)).addPerformanceReview(review);
    }

    @Test
    void shouldAcceptReviewInDifferentMonth() {

        PerformanceReview review = createReview(
                101, LocalDate.of(2027, 1, 10));

        when(reviewDAO.existsForEmployeeInMonth(101, 1, 2027))
                .thenReturn(false);

        assertDoesNotThrow(
                () -> service.addPerformanceReview(review)
        );

        verify(reviewDAO, times(1)).addPerformanceReview(review);
    }

    @Test
    void shouldAcceptReviewForDifferentEmployee() {

        PerformanceReview review = createReview(
                102, LocalDate.of(2026, 12, 20));

        when(reviewDAO.existsForEmployeeInMonth(102, 12, 2026))
                .thenReturn(false);

        assertDoesNotThrow(
                () -> service.addPerformanceReview(review)
        );

        verify(reviewDAO, times(1)).addPerformanceReview(review);
    }
}
