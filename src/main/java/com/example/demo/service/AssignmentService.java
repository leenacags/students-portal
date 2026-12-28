package com.example.demo.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.AssignmentRequest;
import com.example.demo.dto.AssignmentResponse;
import com.example.demo.entity.Assignment;
import com.example.demo.repository.AssignmentRepository;

@Service
public class AssignmentService {
    private final AssignmentRepository repository;

    public AssignmentService(AssignmentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Assignment create(AssignmentRequest r) {
        String reg = r.regNo().trim(), subject = r.subjectId().trim();

        if (r.completedAssignments() > r.totalAssignments())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Completed assignments cannot exceed total assignments");

        if (repository.existsByRegNoAndSubjectIdAndSemester(reg, subject, r.semester()))
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Assignment record already exists for this student, subject and semester");

        int remaining = r.totalAssignments() - r.completedAssignments();

        return repository.save(new Assignment(reg, subject, r.semester(), r.totalAssignments(),
                r.completedAssignments(), remaining, r.mark() == null ? null : r.mark().setScale(2)));
    }

    // GET - FETCH ALL ASSIGNMENT RECORDS
    public List<AssignmentResponse> getAllAssignments() {
        return repository.findAll()
                .stream()
                .map(assignment -> new AssignmentResponse(
                        assignment.getAssignmentId(),
                        assignment.getRegNo(),
                        assignment.getSubjectId(),
                        assignment.getSemester(),
                        assignment.getTotalAssignments(),
                        assignment.getCompletedAssignments(),
                        assignment.getNotCompletedAssignments(),
                        assignment.getMark()))
                .toList();
    }
}