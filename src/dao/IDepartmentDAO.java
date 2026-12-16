package dao;

import entity.Department;
import java.util.List;

public interface IDepartmentDAO {
    Department getDepartmentById(int id);
    List<Department> getAllDepartments();
    void addDepartment(Department data);
    void updateDepartment(Department data);
    void deleteDepartment(int id);
}
