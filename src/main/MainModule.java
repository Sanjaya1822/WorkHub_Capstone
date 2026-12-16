
package main;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

import entity.*;
import service.*;

public class MainModule {

    private static final Scanner in = new Scanner(System.in);

    private static final EmployeeService employees = new EmployeeService();
    private static final DepartmentService departments = new DepartmentService();
    private static final PlantService plants = new PlantService();
    private static final LeaveRequestService leaves = new LeaveRequestService();
    private static final TimesheetService timesheets = new TimesheetService();
    private static final PerformanceReviewService reviews = new PerformanceReviewService();

    // Read integer input
    private static int number(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(in.nextLine().trim());
    }

    // Read string input
    private static String str(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    // Display menu title
    private static void menu(String title) {
        System.out.println("\n========== " + title + " ==========");
    }

    // MAIN METHOD
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     WELCOME TO WORKHUB SYSTEM    ");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Employee Management");
            System.out.println("2. Department Management");
            System.out.println("3. Plant Management");
            System.out.println("4. Leave Request Management");
            System.out.println("5. Timesheet Management");
            System.out.println("6. Performance Review Management");
            System.out.println("0. Exit");
            System.out.println("===============================");

            try {
                int choice = number("Enter your choice: ");

                switch (choice) {

                    case 1:
                        employeeMenu();
                        break;

                    case 2:
                        departmentMenu();
                        break;

                    case 3:
                        plantMenu();
                        break;

                    case 4:
                        leaveMenu();
                        break;

                    case 5:
                        timesheetMenu();
                        break;

                    case 6:
                        reviewMenu();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Thank you for using WorkHub!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");

            } catch (Exception e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }

        in.close();
    }

    // 1. EMPLOYEE MENU
    private static void employeeMenu() {

        menu("EMPLOYEE MANAGEMENT");

        System.out.println("1. Get Employee By ID");
        System.out.println("2. View All Employees");
        System.out.println("3. Add Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");

        int c = number("Choose: ");

        switch (c) {

            case 1:
                System.out.println(
                    employees.getEmployeeById(number("Employee ID: "))
                );
                break;

            case 2:
                employees.getAllEmployees().forEach(System.out::println);
                break;

            case 3:
            case 4: {
                int id = (c == 4) ? number("Employee ID: ") : 0;

                String fn = str("First Name: ");
                String ln = str("Last Name: ");
                String email = str("Email: ");

                int dep = number("Department ID: ");
                int mgr = number("Manager ID (0 for none): ");

                LocalDate date = LocalDate.parse(
                    str("Hire Date (YYYY-MM-DD): ")
                );

                BigDecimal salary = new BigDecimal(str("Salary: "));

                Department d = departments.getDepartmentById(dep);

                Manager m = null;

                if (mgr > 0) {
                    Employee found = employees.getEmployeeById(mgr);

                    m = new Manager(
                        found.getEmployeeID(),
                        found.getFirstName(),
                        found.getLastName(),
                        found.getEmail(),
                        found.getDepartment(),
                        null,
                        found.getHireDate(),
                        found.getSalary()
                    );
                }

                Employee e = new Employee(
                    id, fn, ln, email, d, m, date, salary
                );

                if (c == 3) {
                    employees.addEmployee(e);
                } else {
                    employees.updateEmployee(e);
                }
                break;
            }

            case 5:
                employees.deleteEmployee(number("Employee ID: "));
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // 2. DEPARTMENT MENU
    private static void departmentMenu() {

        menu("DEPARTMENT MANAGEMENT");

        System.out.println("1. Get Department By ID");
        System.out.println("2. View All Departments");
        System.out.println("3. Add Department");
        System.out.println("4. Update Department");
        System.out.println("5. Delete Department");

        int c = number("Choose: ");

        switch (c) {

            case 1:
                System.out.println(
                    departments.getDepartmentById(number("Department ID: "))
                );
                break;

            case 2:
                departments.getAllDepartments().forEach(System.out::println);
                break;

            case 3:
            case 4: {
                int id = (c == 4) ? number("Department ID: ") : 0;

                String name = str("Department Name: ");

                int pid = number("Plant ID (0 for none): ");

                Plant p = (pid == 0) ? null : plants.getPlantById(pid);

                Department d = new Department(id, name, p);

                if (c == 3) {
                    departments.addDepartment(d);
                } else {
                    departments.updateDepartment(d);
                }

                break;
            }

            case 5:
                departments.deleteDepartment(number("Department ID: "));
              
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // 3. PLANT MENU
    private static void plantMenu() {

        menu("PLANT MANAGEMENT");

        System.out.println("1. Get Plant By ID");
        System.out.println("2. View All Plants");
        System.out.println("3. Add Plant");
        System.out.println("4. Update Plant");
        System.out.println("5. Delete Plant");

        int c = number("Choose: ");

        switch (c) {

            case 1:
                System.out.println(
                    plants.getPlantById(number("Plant ID: "))
                );
                break;

            case 2:
                plants.getAllPlants().forEach(System.out::println);
                break;

            case 3:
            case 4: {
                int id = (c == 4) ? number("Plant ID: ") : 0;

                String name = str("Plant Name: ");
                String city = str("City: ");

                Plant p = new Plant(id, name, city);

                if (c == 3) {
                    plants.addPlant(p);
                } else {
                    plants.updatePlant(p);
                }
                break;
            }

            case 5:
                plants.deletePlant(number("Plant ID: "));
                System.out.println("Plant deleted.");
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // 4. LEAVE REQUEST MENU
    private static void leaveMenu() {

        menu("LEAVE REQUEST MANAGEMENT");

        System.out.println("1. Get Leave Request By ID");
        System.out.println("2. View All Leave Requests");
        System.out.println("3. Add Leave Request");
        System.out.println("4. Update Leave Request");
        System.out.println("5. Delete Leave Request");

        int c = number("Choose: ");

        switch (c) {

            case 1:
                System.out.println(
                    leaves.getLeaveRequestById(number("Leave ID: "))
                );
                break;

            case 2:
                leaves.getAllLeaveRequests().forEach(System.out::println);
                break;

            case 3:
            case 4: {
                int id = (c == 4) ? number("Leave ID: ") : 0;

                Employee e = employees.getEmployeeById(
                    number("Employee ID: ")
                );

                String type = str("Leave Type: ");

                LocalDate start = LocalDate.parse(
                    str("Start Date (YYYY-MM-DD): ")
                );

                LocalDate end = LocalDate.parse(
                    str("End Date (YYYY-MM-DD): ")
                );

                String status = str("Status (Pending/Approved/Rejected): ");

                LeaveRequest x = new LeaveRequest(
                    id, e, type, start, end, status
                );

                if (c == 3) {
                    leaves.addLeaveRequest(x);
                } else {
                    leaves.updateLeaveRequest(x);
                }

                System.out.println("Leave request saved successfully.");
                break;
            }

            case 5:
                leaves.deleteLeaveRequest(number("Leave ID: "));
                System.out.println("Leave request deleted.");
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // 5. TIMESHEET MENU
    private static void timesheetMenu() {

        menu("TIMESHEET MANAGEMENT");

        System.out.println("1. Get Timesheet By ID");
        System.out.println("2. View All Timesheets");
        System.out.println("3. Add Timesheet");
        System.out.println("4. Update Timesheet");
        System.out.println("5. Delete Timesheet");

        int c = number("Choose: ");

        switch (c) {

            case 1:
                System.out.println(
                    timesheets.getTimesheetById(number("Timesheet ID: "))
                );
                break;

            case 2:
                timesheets.getAllTimesheets().forEach(System.out::println);
                break;

            case 3:
            case 4: {
                int id = (c == 4) ? number("Timesheet ID: ") : 0;

                Employee e = employees.getEmployeeById(
                    number("Employee ID: ")
                );

                LocalDate date = LocalDate.parse(
                    str("Work Date (YYYY-MM-DD): ")
                );

                BigDecimal hours = new BigDecimal(
                    str("Hours Worked: ")
                );

                BigDecimal overtime = new BigDecimal(
                    str("Overtime Hours: ")
                );

                Timesheet x = new Timesheet(
                    id, e, date, hours, overtime
                );

                if (c == 3) {
                    timesheets.addTimesheet(x);
                } else {
                    timesheets.updateTimesheet(x);
                }

                System.out.println("Timesheet saved successfully.");
                break;
            }

            case 5:
                timesheets.deleteTimesheet(number("Timesheet ID: "));
                System.out.println("Timesheet deleted.");
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // 6. PERFORMANCE REVIEW MENU
    private static void reviewMenu() {

        menu("PERFORMANCE REVIEW MANAGEMENT");

        System.out.println("1. Get Review By ID");
        System.out.println("2. View All Reviews");
        System.out.println("3. Add Review");
        System.out.println("4. Update Review");
        System.out.println("5. Delete Review");

        int c = number("Choose: ");

        switch (c) {

            case 1:
                System.out.println(
                    reviews.getPerformanceReviewById(
                        number("Review ID: ")
                    )
                );
                break;

            case 2:
                reviews.getAllPerformanceReviews()
                       .forEach(System.out::println);
                break;

            case 3:
            case 4: {
                int id = (c == 4) ? number("Review ID: ") : 0;

                Employee e = employees.getEmployeeById(
                    number("Employee ID: ")
                );

                Employee r = employees.getEmployeeById(
                    number("Reviewer ID: ")
                );

                LocalDate date = LocalDate.parse(
                    str("Review Date (YYYY-MM-DD): ")
                );

                int rating = number("Rating (1-5): ");

                String comments = str("Comments: ");

                PerformanceReview x = new PerformanceReview(
                    id, e, r, date, rating, comments
                );

                if (c == 3) {
                    reviews.addPerformanceReview(x);
                } else {
                    reviews.updatePerformanceReview(x);
                }

                System.out.println("Performance review saved successfully.");
                break;
            }

            case 5:
                reviews.deletePerformanceReview(number("Review ID: "));
                System.out.println("Performance review deleted.");
                break;

            default:
                System.out.println("Invalid option.");
        }
    }
}
