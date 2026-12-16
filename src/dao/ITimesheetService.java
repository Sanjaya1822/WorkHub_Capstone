package dao;

import entity.Timesheet;
import java.util.List;

public interface ITimesheetService {

    Timesheet getTimesheetById(int timesheetId);

    List<Timesheet> getAllTimesheets();

    void addTimesheet(Timesheet timesheetData);

    void updateTimesheet(Timesheet timesheetData);

    void deleteTimesheet(int timesheetId);
}