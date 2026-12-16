package service;

import dao.IDepartmentDAO;
import dao.DepartmentDAO;
import dao.IDepartmentService;
import entity.Department;
import java.util.List;

public class DepartmentService implements IDepartmentService {
    private final IDepartmentDAO dao;

    public DepartmentService() { this(new DepartmentDAO()); }
    public DepartmentService(IDepartmentDAO dao) {
        if (dao == null) throw new IllegalArgumentException("DAO cannot be null");
        this.dao = dao;
    }

    @Override public Department getDepartmentById(int id) { return dao.getDepartmentById(id); }
    @Override public List<Department> getAllDepartments() { return dao.getAllDepartments(); }
    @Override public void addDepartment(Department data) {
        if (data == null) throw new IllegalArgumentException("Department cannot be null");
        dao.addDepartment(data);
    }
    @Override public void updateDepartment(Department data) {
        if (data == null) throw new IllegalArgumentException("Department cannot be null");
        dao.updateDepartment(data);
    }
    @Override public void deleteDepartment(int id) { dao.deleteDepartment(id); }
}
