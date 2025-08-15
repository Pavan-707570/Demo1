package com.example.Demo1.controller;

import com.example.Demo1.DTO.EmployeeDto;
import com.example.Demo1.model.Employee;
import com.example.Demo1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/addEmployee")
    public EmployeeDto saveEmployee(@RequestBody EmployeeDto employeeDto)
    {
        return employeeService.addEmployee(employeeDto);
    }
    @GetMapping("/Employees")
    public List<Employee> getAll()
    {
        return employeeService.getAllEmployees();
    }
}
