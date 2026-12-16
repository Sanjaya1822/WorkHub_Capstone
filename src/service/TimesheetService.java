package service;

import dao.ITimesheetDAO;
import dao.TimesheetDAO;
import dao.ITimesheetService;
import entity.Timesheet;
import java.util.List;

public class TimesheetService implements ITimesheetService {
    private final ITimesheetDAO dao;

    public TimesheetService() { this(new TimesheetDAO()); }
    public TimesheetService(ITimesheetDAO dao) {
        if (dao == null) throw new IllegalArgumentException("DAO cannot be null");
        this.dao = dao;
    }

    @Override public Timesheet getTimesheetById(int id) { return dao.getTimesheetById(id); }
    @Override public List<Timesheet> getAllTimesheets() { return dao.getAllTimesheets(); }
    @Override public void addTimesheet(Timesheet data) {
        if (data == null) throw new IllegalArgumentException("Timesheet cannot be null");
        validateHours(data.getHoursWorked());
        dao.addTimesheet(data);
    }
    @Override public void updateTimesheet(Timesheet data) {
        if (data == null) throw new IllegalArgumentException("Timesheet cannot be null");
        validateHours(data.getHoursWorked());
        dao.updateTimesheet(data);
    }
    @Override public void deleteTimesheet(int id) { dao.deleteTimesheet(id); }

    public void validateHours(java.math.BigDecimal hoursWorked) {
        if (hoursWorked == null || hoursWorked.compareTo(java.math.BigDecimal.ZERO) < 0 ||
            hoursWorked.compareTo(new java.math.BigDecimal("24")) > 0) {
            throw new exception.InvalidTimesheetException("Working hours must be between 0 and 24");
        }
    }
}
