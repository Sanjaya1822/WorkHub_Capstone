
package dao;

import entity.LeaveRequest;

public interface ILeaveRequestDAO {

    LeaveRequest getLeaveRequestById(int id);
    java.util.List<LeaveRequest> getAllLeaveRequests();
    void addLeaveRequest(LeaveRequest request);
    void deleteLeaveRequest(int id);


    // Get the employee's remaining leave balance
    int getLeaveBalance(int employeeId, String leaveType);

    // Save the approved leave request
    void updateLeaveRequest(LeaveRequest request);

    // Deduct approved leave days from the balance
    void deductLeaveBalance(
            int employeeId,
            String leaveType,
            long days
    );
}
