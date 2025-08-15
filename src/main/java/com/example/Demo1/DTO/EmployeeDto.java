package com.example.Demo1.DTO;

import com.example.Demo1.model.Employee;

public class EmployeeDto {

    private int id;
    private String name;
    private String designation;

    public EmployeeDto(Employee employee1) {
    }

    public void setId(int id)
    {
        this.id=id;
    }
    public int getId()
    {
        return id;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return name;
    }
    public void setDesignation(String designation)
    {
        this.designation=designation;
    }
    public String getDesignation()
    {
        return designation;
    }
    public EmployeeDto(int id,String name,String designation)
    {
        this.id=id;
        this.name=name;
        this.designation=designation;
    }
    public EmployeeDto()
    {}
}
