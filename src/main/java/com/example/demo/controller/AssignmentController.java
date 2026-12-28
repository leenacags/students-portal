package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.*;
import com.example.demo.entity.Assignment;
import com.example.demo.service.AssignmentService;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {
    private final AssignmentService service;

    public AssignmentController(AssignmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AssignmentResponse> create(@Valid @RequestBody AssignmentRequest request) {
        Assignment a = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new AssignmentResponse(
                a.getAssignmentId(),
                a.getRegNo(),
                a.getSubjectId(),
                a.getSemester(),
                a.getTotalAssignments(),
                a.getCompletedAssignments(),
                a.getNotCompletedAssignments(),
                a.getMark()));
    }

    // GET - DISPLAY ALL ASSIGNMENT RECORDS
    @GetMapping
    public ResponseEntity<List<AssignmentResponse>> getAllAssignments() {
        return ResponseEntity.ok(service.getAllAssignments());
    }
}