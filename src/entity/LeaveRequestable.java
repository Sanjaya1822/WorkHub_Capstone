package entity;

import java.time.LocalDate;

// Interface for employees who can request leave
public interface LeaveRequestable {

    LeaveRequest requestLeave(int leaveID, String leaveType,
                              LocalDate startDate, LocalDate endDate);
}
