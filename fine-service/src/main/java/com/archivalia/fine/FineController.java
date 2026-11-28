package com.archivalia.fine;

import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @GetMapping("/calculate")
    public Map<String, Object> calculate(

        @RequestParam("dueDate")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate dueDate,

        @RequestParam("returnDate")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate returnDate) {

        long late = Math.max(
            0, ChronoUnit.DAYS.between(dueDate, returnDate)
        );

        return Map.of(
            "dueDate", dueDate,
            "returnDate", returnDate,
            "lateDays", late,
            "finePerDay", 10,
            "fineAmount", late * 10
        );
    }
}