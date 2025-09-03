package com.spring.SpringBatch.test;

import java.io.IOException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class TestDemo {
    public static void main(String[] args) throws IOException {
        System.out.println("Find the longest string in a list of strings using Java streams:");
        List<String> strings = Arrays.asList("apple", "banana", "cherry", "date", "grapefruit");

        String s = strings.stream()
                .max(Comparator.comparing(String::length)).get();

        System.out.println("Printing Max length string ::" +s);

        System.out.println("Calculate the average age of a list of Person objects using Java streams:");
        double v = getStdList().stream().mapToInt(Student::getSal).average().orElse(0);
        System.out.println("Priting Avg age ::"+v);

        System.out.println("Merge two sorted lists into a single sorted list using Java streams:");

        List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);

        List<Integer> list = Stream.concat(list1.stream(), list2.stream()).sorted(Comparator.reverseOrder()).toList();
        System.out.println("Merging list :: "+list);

        System.out.println("Find the intersection of two lists using Java streams:");
        List<Integer> list3 = Arrays.asList(1, 2, 5, 7, 9);
        List<Integer> list4 = Arrays.asList(2, 4, 6, 9, 10);

        List<Integer> list5 = list3.stream().filter(list4::contains).toList();
        System.out.println("Printing Intersection of 2 lists : "+ list5);

        System.out.println("Remove duplicates from a list while preserving the order using Java streams:");
        List<Integer> list6 = Arrays.asList(1, 2, 5, 7, 9,5,3,1,6);
        List<Integer> removingDuplicates = list6.stream().distinct().toList();
        System.out.println("removingDuplicates ::"+removingDuplicates);

        System.out.println("Given a list of transactions, find the sum of salarys for each student using Java streams:");
        int sum = getStdList().stream().mapToInt(Student::getSal).sum();
        System.out.println("total sum of student salary ::"+sum);

        Map<String, Integer> collected = getStdList().stream()
                .collect(Collectors.groupingBy(Student::getName, Collectors.summingInt(Student::getSal)));
        System.out.println("Student wise sum of salary "+collected);

        System.out.println("Find the kth smallest element in an array using Java streams:");
        int[] array = {4, 2, 7, 1, 5, 3, 6};
        int k=2;
        int i = Arrays.stream(array).sorted().skip(k - 1).findFirst().orElse(0);
        System.out.println("k th smallest element ::" +i);

        System.out.println("Given a list of strings, find the frequency of each word using Java streams:");
        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry","banana", "apple");
        Map<String, Long> freq = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("freq of each string :: "+ freq );

    }

    public static List<Student> getStdList(){
        Student s1 = new Student("Vabs",90,"IND");
        Student s2 = new Student("Vabs",80,"IND");
        Student s3 = new Student("Amit",30,"IND");
        Student s4 = new Student("Amit",32,"US");
        Student s7 = new Student("Vabs",50,"IND");
        Student s8 = new Student("FED",70,"US");
        Student s5 = new Student("KLD",12,"IND");
        Student s6 = new Student("FED",9,"FRANCE");

        List<Student> stdList = Arrays.asList(s1,s2,s3,s4,s5,s6,s7,s8 );
        return stdList;

    }
}
