package com.example.hrm.service;

import com.example.hrm.entity.Department;
import com.example.hrm.entity.Employee;
import com.example.hrm.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentService departmentService;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentService departmentService) {
        this.employeeRepository = employeeRepository;
        this.departmentService = departmentService;
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee save(Employee employee) {
        // validate department nếu có
        if (employee.getDepartment() != null &&
                employee.getDepartment().getId() != null) {

            Department dept = departmentService.getById(
                    employee.getDepartment().getId()
            );
            employee.setDepartment(dept);
        }
        return employeeRepository.save(employee);
    }

    public List<Employee> getByDepartment(Integer deptId) {
        return employeeRepository.findByDepartment_Id(deptId);
    }
}
