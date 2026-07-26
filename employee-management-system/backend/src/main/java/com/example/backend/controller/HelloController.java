package com.example.backend.controller;

import com.example.backend.dto.HelloRequest;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class HelloController {

    @PostMapping("/hello")
    public String hello(@RequestBody HelloRequest request) {

        return "Hello " + request.getName();
    }

}