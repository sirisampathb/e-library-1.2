package com.archivalia.book;
import jakarta.persistence.*;
@Entity
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String title; public String author; public String category; public int availableCopies;
 public Book(){}
 public Book(String t,String a,String c,int n){title=t;author=a;category=c;availableCopies=n;}
}
