package com.example.hrm.controller;

import com.example.hrm.entity.Employee;
import com.example.hrm.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // GET all employees
    @GetMapping
    public List<Employee> getAll() {
        return employeeService.getAll();
    }

    // GET employees by department
    @GetMapping("/by-department/{id}")
    public List<Employee> getByDepartment(@PathVariable Integer id) {
        return employeeService.getByDepartment(id);
    }

    // POST create employee
    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }
}
