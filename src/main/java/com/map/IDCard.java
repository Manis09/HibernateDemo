package com.map;

import jakarta.persistence.*;

@Entity
public class IDCard {
    @Id
    private int card_Id;
    private String card_Number;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="emp_id")
    private Employee employee;

    public IDCard() {
    }

    public int getCard_Id() {
        return card_Id;
    }

    public void setCard_Id(int card_Id) {
        this.card_Id = card_Id;
    }

    public String getCard_Number() {
        return card_Number;
    }

    public void setCard_Number(String card_Number) {
        this.card_Number = card_Number;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public IDCard(int card_Id, String card_Number, Employee employee) {
        this.card_Id = card_Id;
        this.card_Number = card_Number;
        this.employee = employee;
    }
}
