package com.example.demo.service;
import com.example.demo.entity.Employee;
import java.util.List;

public interface EmployeeService {
    boolean addEmployee(Employee employee);
    boolean updateEmployee(Employee employee);
    boolean deleteEmployee(Integer id);
    Employee getEmployeeById(Integer id);
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByDepartment(Integer deptId);
}
