
package dao;

import entity.Department;
import java.util.List;

public interface IDepartmentService {

    Department getDepartmentById(int departmentId);

    List<Department> getAllDepartments();

    void addDepartment(Department departmentData);

    void updateDepartment(Department departmentData);

    void deleteDepartment(int departmentId);
}
