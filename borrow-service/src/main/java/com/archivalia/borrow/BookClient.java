package com.archivalia.borrow;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name="book-service")
public interface BookClient {
 @PostMapping("/api/books/{id}/checkout") Object checkout(@PathVariable("id") Long id);
 @PostMapping("/api/books/{id}/return") Object giveBack(@PathVariable("id") Long id);
}
