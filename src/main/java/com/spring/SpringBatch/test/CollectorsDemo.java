package com.spring.SpringBatch.test;

import com.spring.SpringBatch.Entity.Customer;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsDemo {
    public static void main(String[] args) {

        Customer cus = new Customer();
        cus.setFirstName("avdd");
        cus.setLastName("meena");
        cus.setGender("male");
        cus.setContact("8082327494");
        cus.setSalary("1000");

        System.out.println("pritning customer "+cus);

        Map<String, Long> collect1 =
                getStdList()
                        .stream()
                        .collect(Collectors.groupingBy(Student::getCountry,Collectors.summingLong(Student::getSal)));

        System.out.println("Printing country wise total Salary :"+collect1);

        System.out.println("");
        Map<String, Long> collect2 = getStdList()
                .stream()
                .collect(Collectors.groupingBy(Student::getCountry, Collectors.counting()));
        System.out.println("Printing country wise count of people :"+collect2);
        System.out.println("");

        Map<String, List<Student>> collect3 = getStdList()
                .stream()
                .collect(Collectors.groupingBy(Student::getCountry));
        collect3.forEach((cntry , names) ->
                System.out.println("Printing country wise Country : "+cntry +
                        " Names :: "+names.stream().map(Student::getName).collect(Collectors.joining(","))));

        System.out.println("To perform sorting ");

        List<Student> studentsList = getStdList();
        studentsList.sort(Comparator
                            .comparingInt(Student::getSal)
                            .thenComparing(Student::getName)
        );
//        System.out.println("Pringiting sorted list:: "+studentsList);

        System.out.println("After perform sorting ::");

        studentsList.stream().forEach(s -> System.out.println(s));

        List<Student> list = getStdList().stream()
                .sorted(Comparator.comparingInt(Student::getSal).thenComparing(Student::getName)).toList();

        System.out.println("");
//        System.out.println("Printing new sorted list:: "+list);
        list.stream().forEach(System.out::println);

        Student student = getStdList().stream().max(Comparator.comparingInt(Student::getSal)).get();
        System.out.println("Printing name of the student having max salary :" +student.getName());
    }




    public static List<Student> getStdList(){
        Student s1 = new Student("Vabs",90,"IND");
        Student s2 = new Student("zass",80,"IND");
        Student s3 = new Student("Amit",20,"IND");
        Student s4 = new Student("ABD",300,"US");
        Student s7 = new Student("PQR",500,"IND");
        Student s8 = new Student("FED",700,"US");
        Student s5 = new Student("KLD",1200,"IND");
        Student s6 = new Student("MNM",900,"FRANCE");

        List<Student> stdList = Arrays.asList(s1,s2,s3,s4,s5,s6,s7,s8 );
        return stdList;

    }
}
