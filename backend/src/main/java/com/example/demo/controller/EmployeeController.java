package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public Result<Void> add(@RequestBody Employee employee) {
        boolean success = employeeService.addEmployee(employee);
        if (success) {
            return Result.success();
        } else {
            return Result.error("添加失败，员工编号可能重复");
        }
    }

    @PutMapping
    public Result<Void> update(@RequestBody Employee employee) {
        boolean success = employeeService.updateEmployee(employee);
        return success ? Result.success() : Result.error("修改失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        boolean success = employeeService.deleteEmployee(id);
        return success ? Result.success() : Result.error("删除失败");
    }

    @GetMapping("/{id}")
    public Result<Employee> getById(@PathVariable Integer id) {
        return Result.success(employeeService.getEmployeeById(id));
    }

    @GetMapping
    public Result<List<Employee>> getAll() {
        return Result.success(employeeService.getAllEmployees());
    }

    @GetMapping("/department/{deptId}")
    public Result<List<Employee>> getByDepartmentId(@PathVariable Integer deptId) {
        return Result.success(employeeService.getEmployeesByDepartment(deptId));
    }
}
