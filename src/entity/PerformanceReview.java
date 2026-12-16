package entity;

import java.time.LocalDate;

public class PerformanceReview {

    private int reviewID;
    private Employee employee;
    private Employee reviewer;
    private LocalDate reviewDate;
    private int rating;
    private String comments;
    private boolean submitted;

    // Default constructor
    public PerformanceReview() {
        reviewID = 0;
        employee = new Employee();
        reviewer = new Employee();
        reviewDate = LocalDate.now();
        rating = 3;
        comments = "No comments";
        submitted = false;
    }

    // Parameterized constructor
    public PerformanceReview(int reviewID, Employee employee, Employee reviewer,
                             LocalDate reviewDate, int rating, String comments) {
        setReviewID(reviewID);
        setEmployee(employee);
        setReviewer(reviewer);
        setReviewDate(reviewDate);
        setRating(rating);
        setComments(comments);
        submitted = false;
    }

    public int getReviewID() {
        return reviewID;
    }

    public void setReviewID(int reviewID) {
        if (reviewID < 0) {
            throw new IllegalArgumentException("Review ID cannot be negative");
        }
        this.reviewID = reviewID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee is required");
        }
        this.employee = employee;
    }

    public Employee getReviewer() {
        return reviewer;
    }

    public void setReviewer(Employee reviewer) {
        if (reviewer == null) {
            throw new IllegalArgumentException("Reviewer is required");
        }
        this.reviewer = reviewer;
    }

    public LocalDate getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(LocalDate reviewDate) {
        if (reviewDate == null) {
            throw new IllegalArgumentException("Review date is required");
        }
        this.reviewDate = reviewDate;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void submit() {
        if (submitted) {
            throw new IllegalStateException("Review is already submitted");
        }
        submitted = true;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    @Override
    public String toString() {
        return "Review ID: " + reviewID
                + "\nEmployee: " + employee.getFullName()
                + "\nRating: " + rating
                + "\nComments: " + comments;
    }
}
