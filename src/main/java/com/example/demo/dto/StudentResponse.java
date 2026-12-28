package com.example.demo.dto;

public record StudentResponse(
        String regNo,
        String name,
        String email,
        Integer currentSemester,
        String department,
        String studentType) {
}
