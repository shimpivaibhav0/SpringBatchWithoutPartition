package com.spring.SpringBatch.demo;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class MyBook{
    private String bookId;
     private String bookName;
     private String authorName;
     private Integer price;

     public String getBookId() {
         return bookId;
     }

     public void setBookId(String bookId) {
         this.bookId = bookId;
     }

     public String getBookName() {
         return bookName;
     }

     public void setBookName(String bookName) {
         this.bookName = bookName;
     }

     public String getAuthorName() {
         return authorName;
     }

     public void setAuthorName(String authorName) {
         this.authorName = authorName;
     }

     public Integer getPrice() {
         return price;
     }

     public void setPrice(Integer price) {
         this.price = price;
     }

    public MyBook() {
    }

    public MyBook(Integer price, String authorName, String bookName, String bookId) {
        this.price = price;
        this.authorName = authorName;
        this.bookName = bookName;
        this.bookId = bookId;
    }

    @Override
    public String toString() {
        return "MyBook{" +
                "bookId='" + bookId + '\'' +
                ", bookName='" + bookName + '\'' +
                ", authorName='" + authorName + '\'' +
                ", price=" + price +
                '}';
    }
}

public class CollectorsGroupingBy {
    public static void main(String[] args) {
        List<MyBook> bookList = new ArrayList<>();
        MyBook b1 = new MyBook(10,"Vabs","3 Idiots","1");
        MyBook b2 = new MyBook(150,"Nilam","48 Idiots","2");
        MyBook b3 = new MyBook(60,"Payal","51 Idiots","3");
        MyBook b4 = new MyBook(700,"Priya","78 Idiots","4");
        MyBook b5 = new MyBook(700,"Payal","78 Idiots","4");
        MyBook b6 = new MyBook(700,"Priya","78 Idiots","4");
        MyBook b7 = new MyBook(700,"Payal","78 Idiots","4");
        MyBook b8 = new MyBook(700,"Vabs","78 Idiots","4");

        bookList = Arrays.asList(b1,b2,b3,b4,b5,b6,b7,b8);

        Map<String, List<MyBook>> collect = bookList.stream().collect(Collectors.groupingBy(MyBook::getAuthorName));
        System.out.println(collect);


    }
}
