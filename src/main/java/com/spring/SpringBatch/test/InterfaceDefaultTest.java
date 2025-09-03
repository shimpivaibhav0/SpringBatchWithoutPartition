package com.spring.SpringBatch.test;

public class InterfaceDefaultTest implements InterOne , InterTwo{

    static final int val1 = 1 << 4;
    public static void main(String ... args) {
        InterfaceDefaultTest it = new InterfaceDefaultTest();
        it.trace();
    }

    @Override
    public void trace() {
        System.out.println("Concreate trace method impl:: "+ val1);
    }
}
