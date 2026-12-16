
package service;

import entity.Department;
import entity.Employee;
import entity.LeaveRequest;
import entity.Manager;
import entity.PerformanceReview;
import entity.Timesheet;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReportGenerator {

    // 1. Get departments sorted by headcount (highest first)
    public static Map<Department, Integer> getDepartmentsByHeadcount(
            List<Employee> employees) {

        Map<Department, Integer> result = new LinkedHashMap<>();

        if (employees == null || employees.isEmpty()) {
            return result;
        }

        Map<Department, Integer> counts = new HashMap<>();

        for (Employee employee : employees) {
            if (employee.getDepartment() != null) {
                Department department = employee.getDepartment();

                counts.put(department,
                        counts.getOrDefault(department, 0) + 1);
            }
        }

        counts.entrySet().stream()
                .sorted(Map.Entry.<Department, Integer>comparingByValue()
                        .reversed())
                .forEach(entry ->
                        result.put(entry.getKey(), entry.getValue()));

        return result;
    }

    // 2. Get employees who are on approved leave today
    public static List<LeaveRequest> getEmployeesOnLeaveToday(
            List<LeaveRequest> requests) {

        List<LeaveRequest> result = new ArrayList<>();

        if (requests == null || requests.isEmpty()) {
            return result;
        }

        LocalDate today = LocalDate.now();

        for (LeaveRequest request : requests) {
            if (request.getStatus().equalsIgnoreCase("Approved")
                    && !today.isBefore(request.getStartDate())
                    && !today.isAfter(request.getEndDate())) {

                result.add(request);
            }
        }

        return result;
    }

    // 3. Get average overtime hours for each department
    // deptLookup is a map of Department ID to Department
    public static Map<Department, BigDecimal> getAverageOvertimeByDepartment(
            List<Timesheet> timesheets,
            Map<Integer, Department> deptLookup) {

        Map<Department, BigDecimal> result = new LinkedHashMap<>();

        if (timesheets == null || timesheets.isEmpty()
                || deptLookup == null || deptLookup.isEmpty()) {
            return result;
        }

        Map<Department, BigDecimal> totalHours = new HashMap<>();
        Map<Department, Integer> counts = new HashMap<>();

        for (Timesheet timesheet : timesheets) {

            Employee employee = timesheet.getEmployee();

            if (employee.getDepartment() == null) {
                continue;
            }

            int departmentID =
                    employee.getDepartment().getDepartmentID();

            Department department = deptLookup.get(departmentID);

            if (department != null) {
                totalHours.put(department,
                        totalHours.getOrDefault(department, BigDecimal.ZERO)
                                .add(timesheet.getOvertimeHours()));

                counts.put(department,
                        counts.getOrDefault(department, 0) + 1);
            }
        }

        for (Department department : totalHours.keySet()) {
            BigDecimal average = totalHours.get(department)
                    .divide(BigDecimal.valueOf(counts.get(department)),
                            2, RoundingMode.HALF_UP);

            result.put(department, average);
        }

        return result;
    }

    // 4. Get top N employees based on average review rating
    public static Map<Employee, Double> getTopRatedEmployees(
            List<PerformanceReview> reviews, int topN) {

        Map<Employee, Double> result = new LinkedHashMap<>();

        if (reviews == null || reviews.isEmpty() || topN <= 0) {
            return result;
        }

        Map<Employee, Integer> totalRatings = new HashMap<>();
        Map<Employee, Integer> reviewCounts = new HashMap<>();

        for (PerformanceReview review : reviews) {
            Employee employee = review.getEmployee();

            totalRatings.put(employee,
                    totalRatings.getOrDefault(employee, 0)
                            + review.getRating());

            reviewCounts.put(employee,
                    reviewCounts.getOrDefault(employee, 0) + 1);
        }

        Map<Employee, Double> averages = new HashMap<>();

        for (Employee employee : totalRatings.keySet()) {
            double average = (double) totalRatings.get(employee)
                    / reviewCounts.get(employee);

            averages.put(employee, average);
        }

        averages.entrySet().stream()
                .sorted(Map.Entry.<Employee, Double>comparingByValue()
                        .reversed())
                .limit(topN)
                .forEach(entry ->
                        result.put(entry.getKey(), entry.getValue()));

        return result;
    }

    // 5. Get pending leave requests from a manager's direct reports
    public static List<LeaveRequest> getPendingLeaveApprovals(
            List<LeaveRequest> requests, Manager manager) {

        List<LeaveRequest> result = new ArrayList<>();

        if (requests == null || requests.isEmpty() || manager == null) {
            return result;
        }

        List<Employee> directReports = manager.getDirectReports();

        for (LeaveRequest request : requests) {

            Employee employee = request.getEmployee();

            if (request.getStatus().equalsIgnoreCase("Pending")
                    && directReports.contains(employee)) {

                result.add(request);
            }
        }

        return result;
    }

    // 6. Get minimum, maximum and average salary by department
    public static Map<Department, Map<String, BigDecimal>>
            getSalaryDistributionByDepartment(List<Employee> employees) {

        Map<Department, Map<String, BigDecimal>> result =
                new LinkedHashMap<>();

        if (employees == null || employees.isEmpty()) {
            return result;
        }

        Map<Department, List<BigDecimal>> salaries = new HashMap<>();

        for (Employee employee : employees) {

            Department department = employee.getDepartment();

            if (department != null) {
                salaries.putIfAbsent(department, new ArrayList<>());

                salaries.get(department).add(employee.getSalary());
            }
        }

        for (Department department : salaries.keySet()) {

            List<BigDecimal> values = salaries.get(department);

            BigDecimal min = values.stream()
                    .min(Comparator.naturalOrder()).get();

            BigDecimal max = values.stream()
                    .max(Comparator.naturalOrder()).get();

            BigDecimal total = BigDecimal.ZERO;

            for (BigDecimal salary : values) {
                total = total.add(salary);
            }

            BigDecimal average = total.divide(
                    BigDecimal.valueOf(values.size()),
                    2, RoundingMode.HALF_UP);

            Map<String, BigDecimal> details = new LinkedHashMap<>();

            details.put("Minimum Salary", min);
            details.put("Maximum Salary", max);
            details.put("Average Salary", average);

            result.put(department, details);
        }

        return result;
    }
}
