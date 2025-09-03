package com.spring.SpringBatch.test;

public interface InterTwo {
    public default void trace(){
        System.out.println("I am tracing in Int_2");
    }
}
