package com.spring.SpringBatch.demo;

public class MyCustomException extends RuntimeException{
    public MyCustomException(String message){
        super(message);
    }
}
