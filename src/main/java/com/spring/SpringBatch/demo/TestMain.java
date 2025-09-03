package com.spring.SpringBatch.demo;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class TestMain {


    public static void main(String[] args) {
        String x = "NAYAN";
        System.out.println("is Palendrome :: "+process(x));
        System.out.println("check with string builder ::" +processPallendrome(x));

        //int[] nums = {1,4,2,6,9,9,3,5};
        List<Integer> numArr = Arrays.asList(1,4,2,6,9,9,3,5);
        int k = 3;
        int kthElement = findKthElement(numArr, k);
        System.out.println("the given "+k+"th Element is :"+kthElement);
    }

    public static boolean process( String input ){
        boolean isPalendrome = false;
        String val = "";
        System.out.println("input entered is "+input);
        char[] charArray = input.toCharArray();
        for(int i=charArray.length-1 ; i >=0 ;i-- ){
            val = val + charArray[i];
        }

        if(val.equals(input)){
            isPalendrome= true;
        }

        return isPalendrome;
    }

    public static boolean processPallendrome(String input){
        StringBuilder sb = new StringBuilder(input);
        sb.reverse();
        return input.contentEquals(sb);
    }

    public static int findKthElement(List<Integer> numArr, int k ){
        Integer kthElement = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int num : numArr){
            if(!pq.contains(num)){
                pq.offer(num);
            }
        }

        while(k>0){
            kthElement = pq.poll();
            k--;
        }
        return kthElement;
    }
}
