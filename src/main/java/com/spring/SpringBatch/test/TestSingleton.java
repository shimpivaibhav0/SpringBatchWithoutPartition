package com.spring.SpringBatch.test;

public class TestSingleton {
    private static TestSingleton instance;
    private TestSingleton (){}

    public static synchronized TestSingleton getInstance(){
        if(instance == null){
            instance = new TestSingleton();
        }
        return instance;
    }

    public static void main(String[] args) {
        TestSingleton a = TestSingleton.getInstance();
        TestSingleton b = TestSingleton.getInstance();
        TestSingleton c = TestSingleton.getInstance();

        System.out.println("a :"+a.hashCode());
        System.out.println("b :"+b.hashCode());
        System.out.println("a :"+c.hashCode());
    }
}


