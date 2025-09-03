package com.spring.SpringBatch.test;

public class SingletonJava {
    private static SingletonJava instance;
    private SingletonJava(){}

    public static synchronized SingletonJava getInstance(){
        if(instance == null){
            instance = new SingletonJava();
        }
        return instance;
    }

    public static void main(String[] args) {
        SingletonJava a =  SingletonJava.getInstance();
        SingletonJava b = SingletonJava.getInstance();
        SingletonJava c = SingletonJava.getInstance();

        System.out.println("s1.hashCode() :: "+a.hashCode());
        System.out.println("s2.hashCode() ::" +b.hashCode());

        System.out.println("s3.hashCode() ::" +c.hashCode());
        if (a == b && c==b ) {
            System.out.println(
                    "Three objects point to the same memory location on the heap i.e, to the same object");
        }
        else {
            String s = "";
            System.out.println(
                    "Three objects DO NOT point to the same memory location on the heap");
        }

    }

}
