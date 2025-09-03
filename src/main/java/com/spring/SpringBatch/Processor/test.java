package com.spring.SpringBatch.Processor;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class test {
    public static void main(String[] args) {
        List<Integer> data = Arrays.asList(10, 20 ,45,55,55,60, 30,35,40,60);
        Optional<Integer> first = data.stream().distinct()
                .sorted(Collections.reverseOrder())
                .skip(2)
                .findFirst();


        System.out.println(first.get());
    }
}
