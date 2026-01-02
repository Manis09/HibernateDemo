package com.map;

import jakarta.persistence.*;

@Entity
public class Emp {
    @Id
    private int emp_id;

    private String name;
    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    public Emp() {
    }

    public Emp(int emp_id, String name, Department department) {
        this.emp_id = emp_id;
        this.name = name;
        this.department = department;
    }

    public int getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
