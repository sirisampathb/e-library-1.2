package com.archivalia.book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DataLoader {
 @Bean CommandLineRunner seed(BookRepository r){return a -> {
  if(r.count()==0){
   r.save(new Book("Clean Code","Robert C. Martin","Programming",5));
   r.save(new Book("Java: The Complete Reference","Herbert Schildt","Programming",3));
   r.save(new Book("Artificial Intelligence","Stuart Russell","AI",4));
   r.save(new Book("Database System Concepts","Silberschatz","DBMS",2));
  }
 };}
}
