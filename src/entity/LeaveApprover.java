package entity;

// Interface for managers who can approve leave
public interface LeaveApprover {

    void approveLeave(LeaveRequest request);
}
