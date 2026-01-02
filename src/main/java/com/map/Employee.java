package com.map;

import jakarta.persistence.*;

@Entity

public class Employee {
    @Id
    private int emp_id;
    @Column(name = "Emp_Name")
    private String name;
   @OneToOne(mappedBy = "employee")
    private IDCard idCard;

    public Employee() {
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

    public IDCard getIdCard() {
        return idCard;
    }

    public void setIdCard(IDCard idCard) {
        this.idCard = idCard;
    }

    public Employee(int emp_id, String name, IDCard idCard) {
        this.emp_id = emp_id;
        this.name = name;
        this.idCard = idCard;
    }
}
