package com.example.demo.dto;

public record SubjectResponse(
    String subjectId,
    String subjectName,
    String staffName,
    Integer semester
) {}
