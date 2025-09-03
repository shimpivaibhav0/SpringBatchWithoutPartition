package com.spring.SpringBatch.demo;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Comparator_rable_Test {
    public static void main(String[] args) {
        List<Integer> intgs = Arrays.asList(12,44,65,56,91);

        //Comparator<Integer> cm = ( i,  j) ->   i%10 > j%10?1:-1;

        Collections.sort(intgs);
        intgs.forEach(x -> System.out.println(""+x));

        System.out.println("now next by using streams");
        intgs.stream().sorted().forEach(  System.out::println);

        Stream.generate(() -> " Hello ").limit(10).forEach(System.out::print);
        System.out.println("");
        Stream.iterate(0,x -> x+2).limit(10)
                .forEach(System.out::println);
    }
}
