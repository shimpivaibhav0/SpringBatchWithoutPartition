package com.spring.SpringBatch.demo;


import com.spring.SpringBatch.DTO.Employee;

import java.io.*;
import java.util.Optional;

public class OptionalTest {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Optional<Object> o = Optional.ofNullable(null);
        o.ifPresent(System.out::print);

        Employee em = new Employee( 1,"Vabs", "Mumbai","India");


        FileOutputStream fis = new FileOutputStream("test.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fis);
        oos.writeObject(em);

        Optional<String> opt = Optional.of("Value");
        System.out.println("checking use  of orElse...");
        String result = opt.orElse(printThis());
        System.out.println(result);

        System.out.println("------------");
        System.out.println("Using Or else Get");
        String s = opt.orElseGet(() -> printThis());
        System.out.println(s);

        FileInputStream fist = new FileInputStream("test.txt");
        ObjectInputStream ois = new ObjectInputStream(fist);
        Object o1 = (Employee)ois.readObject();

        System.out.println("Printing inside read obj :: "+o1);
    }
    public static String printThis(){
        System.out.println("inside printThis method");
         return "Success Call";
    }
}
