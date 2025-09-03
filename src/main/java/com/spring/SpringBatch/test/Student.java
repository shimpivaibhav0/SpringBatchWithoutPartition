package com.spring.SpringBatch.test;

import java.util.Objects;

public class Student {
    private String name;
    private Integer sal;
    private String country;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSal() {
        return sal;
    }

    public void setSal(Integer sal) {
        this.sal = sal;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Student(String name, Integer sal, String country) {
        this.name = name;
        this.sal = sal;
        this.country = country;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;
        return Objects.equals(name, student.name) && Objects.equals(sal, student.sal) && Objects.equals(country, student.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, sal, country);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", sal=" + sal +
                ", country='" + country + '\'' +
                '}';
    }
}
