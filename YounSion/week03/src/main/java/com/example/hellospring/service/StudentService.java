package com.example.hellospring.service;

import com.example.hellospring.dto.StudentJoinRequest;
import com.example.hellospring.entity.Student;
import com.example.hellospring.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional
    public Long join(StudentJoinRequest request) {
        // 1. 중복 검증 로직 (Service의 역할)
        validateDuplicateStudent(request.getEmail());

        // 2. 저장 및 식별자 반환
        Student student = request.toEntity();
        return studentRepository.save(student).getId();
    }

    private void validateDuplicateStudent(String email) {
        studentRepository.findByEmail(email)
                .ifPresent(m -> { throw new IllegalStateException("이미 존재하는 회원입니다."); });
    }
}
