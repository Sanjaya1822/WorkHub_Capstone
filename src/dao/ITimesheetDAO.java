package dao;

import entity.Timesheet;
import java.util.List;

public interface ITimesheetDAO {
    Timesheet getTimesheetById(int id);
    List<Timesheet> getAllTimesheets();
    void addTimesheet(Timesheet data);
    void updateTimesheet(Timesheet data);
    void deleteTimesheet(int id);
}
