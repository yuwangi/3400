package com.example.demo.service.impl;

import com.example.demo.entity.Department;
import com.example.demo.mapper.DepartmentMapper;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private static final Logger log = LoggerFactory.getLogger(DepartmentServiceImpl.class);
    private final DepartmentMapper departmentMapper;
    private final EmployeeMapper employeeMapper;

    public DepartmentServiceImpl(DepartmentMapper departmentMapper, EmployeeMapper employeeMapper) {
        this.departmentMapper = departmentMapper;
        this.employeeMapper = employeeMapper;
    }

    @Override
    @Transactional
    public boolean addDepartment(Department department) {
        log.info("Adding department: {}", department.getName());
        int rows = departmentMapper.insert(department);
        return rows > 0;
    }

    @Override
    @Transactional
    public boolean updateDepartment(Department department) {
        log.info("Updating department with id: {}", department.getId());
        int rows = departmentMapper.update(department);
        return rows > 0;
    }

    @Override
    @Transactional
    public boolean removeDepartment(Long id) {
        log.info("Removing department with id: {}", id);
        int employeeCount = employeeMapper.countByDepartmentId(id.intValue());
        if (employeeCount > 0) {
            log.warn("Cannot remove department {} because it has {} employees", id, employeeCount);
            return false;
        }
        int rows = departmentMapper.deleteById(id.intValue());
        return rows > 0;
    }

    @Override
    public Department getDepartmentById(Integer id) {
        log.info("Fetching department with id: {}", id);
        return departmentMapper.findById(id);
    }

    @Override
    public List<Department> getAllDepartments() {
        log.info("Fetching all departments");
        return departmentMapper.findAll();
    }
}
