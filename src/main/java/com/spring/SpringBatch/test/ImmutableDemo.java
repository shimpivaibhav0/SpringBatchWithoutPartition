package com.spring.SpringBatch.test;

public final class ImmutableDemo {
    private final String name;
    private final String sal;
    private final String age;

    public ImmutableDemo(String name, String sal, String age){
        this.name = name;
        this.sal = sal;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public String getSal(){
        return sal;
    }

    public String getAge(){
        return age;
    }
}
