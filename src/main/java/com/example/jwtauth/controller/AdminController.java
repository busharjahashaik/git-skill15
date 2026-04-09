package com.example.jwtauth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @PostMapping("/add")
    public ResponseEntity<String> addRecord() {
        return ResponseEntity.ok("Record added successfully by ADMIN.");
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteRecord() {
        return ResponseEntity.ok("Record deleted successfully by ADMIN.");
    }
}
