package service;

import dao.IEmployeeDAO;
import dao.EmployeeDAO;
import dao.IEmployeeService;
import entity.Employee;
import java.util.List;

public class EmployeeService implements IEmployeeService {
    private final IEmployeeDAO dao;

    public EmployeeService() { this(new EmployeeDAO()); }
    public EmployeeService(IEmployeeDAO dao) {
        if (dao == null) throw new IllegalArgumentException("DAO cannot be null");
        this.dao = dao;
    }

    @Override public Employee getEmployeeById(int id) { return dao.getEmployeeById(id); }
    @Override public List<Employee> getAllEmployees() { return dao.getAllEmployees(); }
    @Override public void addEmployee(Employee data) {
        if (data == null) throw new IllegalArgumentException("Employee cannot be null");
        dao.addEmployee(data);
    }
    @Override public void updateEmployee(Employee data) {
        if (data == null) throw new IllegalArgumentException("Employee cannot be null");
        dao.updateEmployee(data);
    }
    @Override public void deleteEmployee(int id) { dao.deleteEmployee(id); }
}
