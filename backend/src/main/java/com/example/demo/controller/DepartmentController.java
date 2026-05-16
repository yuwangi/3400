package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public Result<Void> add(@RequestBody Department department) {
        boolean success = departmentService.addDepartment(department);
        return success ? Result.success() : Result.error("添加失败");
    }

    @PutMapping
    public Result<Void> update(@RequestBody Department department) {
        boolean success = departmentService.updateDepartment(department);
        return success ? Result.success() : Result.error("修改失败");
    }

    @GetMapping("/{id}")
    public Result<Department> getById(@PathVariable Integer id) {
        return Result.success(departmentService.getDepartmentById(id));
    }

    @GetMapping
    public Result<List<Department>> getAll() {
        return Result.success(departmentService.getAllDepartments());
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean success = departmentService.removeDepartment(id);
        if (success) {
            return Result.success();
        } else {
            return Result.error("删除失败，可能存在关联员工");
        }
    }
}
