package com.example.demo.mapper;

import com.example.demo.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface EmployeeMapper {
    int insert(Employee employee);
    int deleteById(@Param("id") Integer id);
    int update(Employee employee);
    Employee findById(@Param("id") Integer id);
    Employee findByEmpNumber(@Param("empNumber") String empNumber);
    List<Employee> findByDepartmentId(@Param("departmentId") Integer departmentId);
    int countByDepartmentId(@Param("departmentId") Integer departmentId);
    List<Employee> findAll();
}
