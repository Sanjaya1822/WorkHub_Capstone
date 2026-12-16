package dao;

import entity.Employee;
import java.util.List;

public interface IEmployeeDAO {
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
    void addEmployee(Employee data);
    void updateEmployee(Employee data);
    void deleteEmployee(int id);
}
