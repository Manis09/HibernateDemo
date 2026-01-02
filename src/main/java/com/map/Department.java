package com.map;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department {
    @Id
    private int dept_id;
    private String name;
    @OneToMany(mappedBy = "department")
    private List<Emp> empList;

    public int getDept_id() {
        return dept_id;
    }

    public void setDept_id(int dept_id) {
        this.dept_id = dept_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Emp> getEmpList() {
        return empList;
    }

    public void setEmpList(List<Emp> empList) {
        this.empList = empList;
    }

    public Department(int dept_id, String name, List<Emp> empList) {
        this.dept_id = dept_id;
        this.name = name;
        this.empList = empList;
    }

    public Department() {
    }
}
