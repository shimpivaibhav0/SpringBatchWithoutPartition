package com.spring.SpringBatch.demo;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ExpTest {
    public void getMsg() {
        throw  new MyCustomException("This is custom Exception");
    }

    public static void main(String[] args) {
        /*ExpTest ex = new ExpTest();
        ex.getMsg();*/

        /*Map<String,Integer> map = new HashMap<>();
        List<String > list = Arrays.asList("abc", "Vaibhav","abc","Payal","Prastut","Vaibhav","swapneel","abc");
        for (String str : list) {
            int length = str.length();
            map.merge(str, length, (oldValue, newValue) -> newValue);
        }
        System.out.println(map);*/

        Person p1 = new Person("Vabs",200);
        Person p2 = new Person("Vabs",2000);

        System.out.println("p1.equals(p2) :: "+p1.equals(p2));
        System.out.println("Printing p1 ::" +p1.toString());

    }
}
