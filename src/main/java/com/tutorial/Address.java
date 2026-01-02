package com.tutorial;

import jakarta.persistence.*;
import org.hibernate.Length;

import java.util.Arrays;
import java.util.Date;

@Entity
@Table(name = "student_address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int addressid;

    @Column(name = "STREET", length = 50)
    private String street;

    @Column(length = 50)
    private String city;

    @Column(name = "is_Open")
    private boolean isOpen;

    @Transient
    private int x;

    @Lob
    private byte[] image;

    @Temporal(TemporalType.DATE)
    private Date addedDate;

    public Address() {
    }

    public Address(int addressid, String street, String city, boolean isOpen, int x, byte[] image, Date addedDate) {
        this.addressid = addressid;
        this.street = street;
        this.city = city;
        this.isOpen = isOpen;
        this.x = x;
        this.image = image;
        this.addedDate = addedDate;
    }

    public int getAddressid() {
        return addressid;
    }

    public void setAddressid(int addressid) {
        this.addressid = addressid;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }

    @Override
    public String toString() {
        return "Address{" +
                "addressid=" + addressid +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", isOpen=" + isOpen +
                ", x=" + x +
                ", image=" + Arrays.toString(image) +
                ", addedDate=" + addedDate +
                '}';
    }
}
