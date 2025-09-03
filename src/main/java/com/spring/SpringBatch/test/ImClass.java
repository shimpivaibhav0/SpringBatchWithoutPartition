package com.spring.SpringBatch.test;

public final class ImClass {
    private final String name;
    private final Integer salary;
    private final String country;

    public ImClass(String name, Integer salary, String country){
        this.name = name;
        this.country = country;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public Integer getSalary() {
        return salary;
    }

    public String getCountry() {
        return country;
    }
}
