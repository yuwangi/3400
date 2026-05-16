package com.example.demo.service.impl;

import com.example.demo.entity.Employee;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    @Override
    @Transactional
    public boolean addEmployee(Employee employee) {
        log.info("Adding employee: {}", employee.getEmpNumber());
        Employee existing = employeeMapper.findByEmpNumber(employee.getEmpNumber());
        if (existing != null) {
            log.warn("Employee with number {} already exists", employee.getEmpNumber());
            return false;
        }
        int rows = employeeMapper.insert(employee);
        return rows > 0;
    }

    @Override
    @Transactional
    public boolean updateEmployee(Employee employee) {
        log.info("Updating employee with id: {}", employee.getId());
        int rows = employeeMapper.update(employee);
        return rows > 0;
    }

    @Override
    @Transactional
    public boolean deleteEmployee(Integer id) {
        log.info("Deleting employee with id: {}", id);
        int rows = employeeMapper.deleteById(id);
        return rows > 0;
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        log.info("Fetching employee with id: {}", id);
        return employeeMapper.findById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeMapper.findAll();
    }

    @Override
    public List<Employee> getEmployeesByDepartment(Integer deptId) {
        log.info("Fetching employees for department id: {}", deptId);
        return employeeMapper.findByDepartmentId(deptId);
    }
}
