package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SubjectRequest;
import com.example.demo.dto.SubjectResponse;
import com.example.demo.entity.Subject;
import com.example.demo.service.SubjectService;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    private final SubjectService service;

    public SubjectController(SubjectService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<SubjectResponse> create(@Valid @RequestBody SubjectRequest request) {
        Subject subject = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(subject));
    }

    @GetMapping
    public ResponseEntity<List<SubjectResponse>> getAllSubjects() {
        return ResponseEntity.ok(
            service.getAllSubjects().stream().map(this::toResponse).toList()
        );
    }

    private SubjectResponse toResponse(Subject subject) {
        return new SubjectResponse(
            subject.getSubjectId(),
            subject.getSubjectName(),
            subject.getStaffName(),
            subject.getSemester()
        );
    }
}
