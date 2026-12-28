package com.example.demo.dto;
import java.math.BigDecimal;
public record AssignmentResponse(Long assignmentId, String regNo, String subjectId, Integer semester,
    Integer totalAssignments, Integer completedAssignments, Integer notCompletedAssignments, BigDecimal mark) {}