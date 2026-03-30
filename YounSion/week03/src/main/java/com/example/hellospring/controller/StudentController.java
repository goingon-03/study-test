package com.example.hellospring.controller;

import com.example.hellospring.dto.StudentJoinRequest;
import com.example.hellospring.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// StudentController.java
@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/api/students")
    public ResponseEntity<String> register(@RequestBody StudentJoinRequest request) {
        // Entity 대신 DTO를 파라미터로 받음
        studentService.join(request);
        return ResponseEntity.ok("등록 성공!");
    }
}
