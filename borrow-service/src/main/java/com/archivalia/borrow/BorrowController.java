package com.archivalia.borrow;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.*;
import java.util.*;
@RestController
@RequestMapping("/api/borrow")
public class BorrowController {
 private final BorrowRepository repo; private final BookClient books; private final FineClient fines;
 public BorrowController(BorrowRepository r,BookClient b,FineClient f){repo=r;books=b;fines=f;}

 @PostMapping("/{bookId}")
 public ResponseEntity<?> borrow(@PathVariable Long bookId,@RequestParam(defaultValue="user") String username){
   try{
     books.checkout(bookId);
     BorrowRecord x=new BorrowRecord(); x.bookId=bookId; x.username=username;
     x.borrowedDate=LocalDate.now(); x.dueDate=LocalDate.now().plusDays(14); x.status="BORROWED";
     return ResponseEntity.ok(repo.save(x));
   }catch(Exception e){return ResponseEntity.status(409).body(Map.of("error","Book could not be borrowed","detail",e.getMessage()));}
 }

 @GetMapping("/my") public List<BorrowRecord> my(@RequestParam(defaultValue="user") String username){return repo.findByUsername(username);}

 @PostMapping("/{id}/return")
 public ResponseEntity<?> returnBook(@PathVariable Long id,@RequestParam(required=false) LocalDate returnDate){
   return repo.findById(id).map(x -> {
     if(!"BORROWED".equals(x.status)) return ResponseEntity.badRequest().body(Map.of("error","Already returned"));
     x.returnedDate=returnDate==null?LocalDate.now():returnDate; x.status="RETURNED"; books.giveBack(x.bookId);
     Object fine=fines.calculate(x.dueDate,x.returnedDate); repo.save(x);
     return ResponseEntity.ok(Map.of("borrow",x,"fine",fine));
   }).orElse(ResponseEntity.notFound().build());
 }
}
