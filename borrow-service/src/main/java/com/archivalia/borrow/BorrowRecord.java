package com.archivalia.borrow;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
public class BorrowRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long bookId; public String username; public LocalDate borrowedDate; public LocalDate dueDate; public LocalDate returnedDate; public String status;
 public BorrowRecord(){}
}
