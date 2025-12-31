package com.example.hrm.controller;

import com.example.hrm.entity.Department;
import com.example.hrm.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // GET all departments
    @GetMapping
    public List<Department> getAll() {
        return departmentService.getAllDepartments();
    }

    // GET department by id
    @GetMapping("/{id}")
    public Department getById(@PathVariable Integer id) {
        return departmentService.getById(id);
    }

    // POST create department
    @PostMapping
    public Department create(@RequestBody Department department) {
        return departmentService.save(department);
    }
}
