package com.spring.SpringBatch.test;

import java.util.*;
import java.util.function.Function;
import java.util.stream.IntStream;

public class MainDemo {

    public static void main(String[] args) {
       /*
        // code to reverse intger array without using any inbuild method
        int[] intArr = {1,2,3,4,5,6,7,8,9,10};

        int start=0;
        int end =intArr.length-1;

        while(start <end){
            int temp = intArr[start];
            intArr[start] = intArr[end];
            intArr[end] = temp;
            start++;
            end--;
        }

//        Arrays.stream(intArr).forEach(System.out::print);
        System.out.println(Arrays.toString(intArr));
        */

        int[] intArr = {1,2,3,4,5,6,7,8,9,10};
        int[] reversedArray = IntStream.range(0, intArr.length)
                .map(i -> intArr[intArr.length - 1 - i])
                .toArray();
        System.out.println("Printing reversed array :: "+Arrays.toString(reversedArray));


       /* Integer[] intArr = {1,2,3,4,5,6,7,8,9,10};
        Map<Integer, Integer> hashmap = new HashMap<>();

        ImmutableClassRevised im = new ImmutableClassRevised("Amit","Salary",1000);
        System.out.println(im.toString());*/

        /*JavaStaticTest jt = null;
        JavaStaticTest.show();*/

        Student s1 = new Student("vaibhav",100,"India");
        Student s2 = new Student("vaibhav",100,"India");

        Student s3 = s2;
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());
//        System.out.println("check equal :: "+s1.equals(s2));

        List<String> cities = new ArrayList<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Goa");
        cities.add("Pune");

//        Function<String ,Character > val = (city) ->{return city.charAt(0);};
        cities.stream().map((city) ->{return city.charAt(0);}).forEach(System.out::println);
    }

}
