package service;

import dao.ILeaveRequestService;
import dao.ILeaveRequestDAO;
import dao.LeaveRequestDAO;
import entity.LeaveRequest;
import entity.Manager;
import exception.InsufficientLeaveBalanceException;
import exception.UnauthorizedApprovalException;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LeaveRequestService implements ILeaveRequestService {
    private final ILeaveRequestDAO dao;

    public LeaveRequestService() { this(new LeaveRequestDAO()); }
    public LeaveRequestService(ILeaveRequestDAO dao) {
        if (dao == null) throw new IllegalArgumentException("DAO cannot be null");
        this.dao = dao;
    }

    @Override public LeaveRequest getLeaveRequestById(int id) { return dao.getLeaveRequestById(id); }
    @Override public List<LeaveRequest> getAllLeaveRequests() { return dao.getAllLeaveRequests(); }
    @Override public void addLeaveRequest(LeaveRequest data) {
        if (data == null) throw new IllegalArgumentException("Leave request cannot be null");
        validateLeaveBalance(data);
        dao.addLeaveRequest(data);
    }
    @Override public void updateLeaveRequest(LeaveRequest data) {
        if (data == null) throw new IllegalArgumentException("Leave request cannot be null");
        dao.updateLeaveRequest(data);
    }
    @Override public void deleteLeaveRequest(int id) { dao.deleteLeaveRequest(id); }

    public int getLeaveBalance(int employeeId, String leaveType) { return dao.getLeaveBalance(employeeId, leaveType); }

    public void validateLeaveBalance(LeaveRequest request) {
        if (request == null) throw new IllegalArgumentException("Leave request cannot be null");
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
        int balance = dao.getLeaveBalance(request.getEmployee().getEmployeeID(), request.getLeaveType());
        checkSufficientBalance(days, balance);
    }

public void checkSufficientBalance(
        long requestedDays, int availableDays) {

        if (requestedDays <= 0 || availableDays < 0) {
            throw new IllegalArgumentException(
                    "Invalid leave days or balance");
        }

        if (requestedDays > availableDays) {
            throw new InsufficientLeaveBalanceException(
                    "Insufficient leave balance. Available: "
                    + availableDays
                    + ", Requested: "
                    + requestedDays
            );
        }
    }

public void approveLeave(LeaveRequest request, Manager approver) {

        if (request == null || approver == null) {
            throw new IllegalArgumentException(
                    "Leave request and approver are required");
        }

        // Check whether the approver is the employee's manager.
        Manager employeeManager = request.getEmployee().getManager();

        if (employeeManager == null ||
                employeeManager.getEmployeeID() != approver.getEmployeeID()) {

            throw new UnauthorizedApprovalException(
                    "Only the employee's assigned manager can approve leave");
        }

        // Calculate requested leave days.
        long requestedDays = request.calculateDays();

        int employeeId = request.getEmployee().getEmployeeID();
        String leaveType = request.getLeaveType();

        // Get balance through DAO.
        int availableDays = dao.getLeaveBalance(
                employeeId, leaveType
        );

        // Check sufficient balance.
        checkSufficientBalance(requestedDays, availableDays);

        // Change status.
        request.approve();

        // Save approved request.
        dao.updateLeaveRequest(request);

        // Deduct leave balance.
        dao.deductLeaveBalance(
                employeeId, leaveType, requestedDays
        );
    }
}
