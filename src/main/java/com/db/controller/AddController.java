package com.db.controller;

import com.db.model.AddRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AddController {

    @PostMapping("/add")
    public ResponseEntity<Integer> addNumbers(@RequestBody AddRequest request) {
        int sum = request.getNum1() + request.getNum2();
        return ResponseEntity.ok(sum);
    }
}
