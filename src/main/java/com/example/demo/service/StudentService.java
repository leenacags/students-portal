package com.example.demo.service;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Student createStudent(StudentRequest request) {
        String regNo = request.regNo().trim();
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (studentRepository.existsById(regNo)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A student with this registration number already exists");
        }

        if (studentRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A student with this email already exists");
        }

        Student student = new Student(
                regNo,
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password()),
                request.currentSemester(),
                request.department().trim(),
                request.studentType().trim());

        return studentRepository.save(student);
    }

    // GET - FETCH ALL STUDENTS
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentResponse(
                        student.getRegNo(),
                        student.getName(),
                        student.getEmail(),
                        student.getCurrentSemester(),
                        student.getDepartment(),
                        student.getStudentType()))
                .collect(Collectors.toList());
    }
}
