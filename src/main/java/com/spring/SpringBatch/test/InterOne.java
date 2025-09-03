package com.spring.SpringBatch.test;

public interface InterOne {
    public default void trace(){
        System.out.println("I am tracing in Int_1");
    }
}
