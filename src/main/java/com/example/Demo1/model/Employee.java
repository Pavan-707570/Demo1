package com.example.Demo1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    private int id;
    private String name;
    private String designation;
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
    public Employee(int id,String name,String designation)
    {
        this.id=id;
        this.name=name;
        this.designation=designation;
    }
    public Employee()
    {}
}
