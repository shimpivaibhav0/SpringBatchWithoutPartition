package com.spring.SpringBatch.DTO;

import java.io.Serializable;

public class Employee implements Serializable {
    private Integer StudentId;
    private String StudentName;
    private String address;
    private String Country;

    public Employee() {
    }

    public Employee(Integer studentId, String studentName, String address, String country) {
        StudentId = studentId;
        StudentName = studentName;
        this.address = address;
        Country = country;
    }

    public Integer getStudentId() {
        return StudentId;
    }

    public void setStudentId(Integer studentId) {
        StudentId = studentId;
    }

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "StudentId=" + StudentId +
                ", StudentName='" + StudentName + '\'' +
                ", address='" + address + '\'' +
                ", Country='" + Country + '\'' +
                '}';
    }
}
