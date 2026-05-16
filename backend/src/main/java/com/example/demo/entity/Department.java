package com.example.demo.entity;

import lombok.Data;
import java.util.List;

@Data
public class Department {
    private Integer id;
    private String name;
    private List<Employee> employees;
}
