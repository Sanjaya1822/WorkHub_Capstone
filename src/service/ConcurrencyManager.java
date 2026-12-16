
package service;

import entity.Employee;
import entity.LeaveRequest;
import entity.Manager;
import entity.PayrollRecord;
import entity.PerformanceReview;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrencyManager {

    // 1. Parallel monthly payroll calculation
    public List<PayrollRecord> calculatePayroll(
            List<Employee> employees) throws Exception {

        long startTime = System.currentTimeMillis();

        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        List<Future<PayrollRecord>> futures = new ArrayList<>();

        int payrollID = 1;

        for (Employee employee : employees) {

            final int id = payrollID++;

            Future<PayrollRecord> future = executor.submit(() -> {

                BigDecimal grossPay = employee.getSalary();
                BigDecimal deductions = BigDecimal.ZERO;

                return new PayrollRecord(
                        id, employee, grossPay, deductions);
            });

            futures.add(future);
        }

        List<PayrollRecord> payrollRecords = new ArrayList<>();

        for (Future<PayrollRecord> future : futures) {
            payrollRecords.add(future.get());
        }

        executor.shutdown();

        long endTime = System.currentTimeMillis();

        System.out.println("Payroll calculation completed");
        System.out.println("Employees processed: "
                + payrollRecords.size());
        System.out.println("Total time: "
                + (endTime - startTime) + " ms");

        return payrollRecords;
    }

    // 2. Bulk leave balance recalculation
    public Map<Integer, Integer> recalculateLeaveBalances(
            List<Employee> employees, int annualLeaveBalance)
            throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        Map<Integer, Integer> leaveBalances =
                new ConcurrentHashMap<>();

        List<Future<?>> futures = new ArrayList<>();

        for (Employee employee : employees) {

            Future<?> future = executor.submit(() -> {

                leaveBalances.put(
                        employee.getEmployeeID(),
                        annualLeaveBalance);
            });

            futures.add(future);
        }

        for (Future<?> future : futures) {
            future.get();
        }

        executor.shutdown();

        System.out.println("Leave balances recalculated");
        System.out.println("Employees processed: "
                + leaveBalances.size());

        return leaveBalances;
    }

    // 3. Review cycle reminder sweep
    public ConcurrentLinkedQueue<String> sendReviewReminders(
            List<Employee> employeesDueForReview) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        ConcurrentLinkedQueue<String> notifications =
                new ConcurrentLinkedQueue<>();

        List<Future<?>> futures = new ArrayList<>();

        for (Employee employee : employeesDueForReview) {

            Future<?> future = executor.submit(() -> {

                Manager manager = employee.getManager();

                if (manager != null) {

                    String message = "Reminder: "
                            + employee.getFullName()
                            + " is due for a performance review. Manager: "
                            + manager.getFullName();

                    notifications.add(message);
                }
            });

            futures.add(future);
        }

        for (Future<?> future : futures) {
            future.get();
        }

        executor.shutdown();

        System.out.println("Review reminder sweep completed");
        System.out.println("Notifications queued: "
                + notifications.size());

        return notifications;
    }

    // 4. HR Dashboard load using CompletableFuture
    public void loadHRDashboard(
            List<Employee> employees,
            List<LeaveRequest> leaveRequests,
            List<PerformanceReview> reviews,
            List<PayrollRecord> payrollRecords) {

        CompletableFuture<Integer> headcount =
                CompletableFuture.supplyAsync(
                        () -> employees.size());

        CompletableFuture<Integer> pendingLeaves =
                CompletableFuture.supplyAsync(() ->
                        (int) leaveRequests.stream()
                                .filter(request ->
                                        request.getStatus()
                                                .equalsIgnoreCase("Pending"))
                                .count());

        CompletableFuture<Double> reviewCompletion =
                CompletableFuture.supplyAsync(() -> {

                    if (employees.isEmpty()) {
                        return 0.0;
                    }

                    long completed = reviews.stream()
                            .filter(PerformanceReview::isSubmitted)
                            .map(PerformanceReview::getEmployee)
                            .distinct()
                            .count();

                    return completed * 100.0 / employees.size();
                });

        CompletableFuture<String> payrollStatus =
                CompletableFuture.supplyAsync(() -> {

                    if (employees.isEmpty()) {
                        return "No employees";
                    }

                    if (payrollRecords.size() >= employees.size()) {
                        return "Completed";
                    }

                    return "Pending";
                });

        CompletableFuture.allOf(
                headcount,
                pendingLeaves,
                reviewCompletion,
                payrollStatus
        ).join();

        System.out.println("\n----- HR DASHBOARD -----");

        System.out.println("Total Employees: "
                + headcount.join());

        System.out.println("Pending Leave Requests: "
                + pendingLeaves.join());

        System.out.printf("Review Completion: %.2f%%%n",
                reviewCompletion.join());

        System.out.println("Payroll Status: "
                + payrollStatus.join());

        System.out.println("Dashboard loaded successfully");
    }
}
