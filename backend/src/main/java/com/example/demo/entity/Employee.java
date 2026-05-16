package com.example.demo.entity;

import lombok.Data;

@Data
public class Employee {
    private Integer id;
    private String empNumber;
    private String name;
    private Integer departmentId;
    private Department department;
}
