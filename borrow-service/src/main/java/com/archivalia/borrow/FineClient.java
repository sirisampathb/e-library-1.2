package com.archivalia.borrow;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@FeignClient(name="fine-service")
public interface FineClient {
 @GetMapping("/api/fines/calculate")
 Object calculate(@RequestParam("dueDate") LocalDate dueDate,@RequestParam("returnDate") LocalDate returnDate);
}
