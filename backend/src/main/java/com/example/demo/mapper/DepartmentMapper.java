package com.example.demo.mapper;

import com.example.demo.entity.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DepartmentMapper {
    int insert(Department department);
    int deleteById(@Param("id") Integer id);
    int update(Department department);
    Department findById(@Param("id") Integer id);
    List<Department> findAll();
}
