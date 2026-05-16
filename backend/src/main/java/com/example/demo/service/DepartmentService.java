package com.example.demo.service;
import com.example.demo.entity.Department;
import java.util.List;

public interface DepartmentService {
    boolean addDepartment(Department department);
    boolean updateDepartment(Department department);
    boolean removeDepartment(Long id);
    Department getDepartmentById(Integer id);
    List<Department> getAllDepartments();
}
