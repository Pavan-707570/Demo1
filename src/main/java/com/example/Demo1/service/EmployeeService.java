package com.example.Demo1.service;


import com.example.Demo1.DTO.EmployeeDto;
import com.example.Demo1.model.Employee;
import com.example.Demo1.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeDto addEmployee(EmployeeDto employeeDto)
    {
        Employee obj=new Employee();
        obj.setId(employeeDto.getId());
        obj.setName(employeeDto.getName());
        obj.setDesignation(employeeDto.getDesignation());
        employeeRepository.save(obj);
        return employeeDto;
    }
    public List<Employee> getAllEmployees()
    {
        return employeeRepository.findAll();
    }
}
