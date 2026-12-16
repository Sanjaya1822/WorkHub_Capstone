package dao;

import entity.LeaveRequest;
import java.util.List;

public interface ILeaveRequestService {

    LeaveRequest getLeaveRequestById(int leaveRequestId);

    List<LeaveRequest> getAllLeaveRequests();

    void addLeaveRequest(LeaveRequest leaveRequestData);

    void updateLeaveRequest(LeaveRequest leaveRequestData);

    void deleteLeaveRequest(int leaveRequestId);
}