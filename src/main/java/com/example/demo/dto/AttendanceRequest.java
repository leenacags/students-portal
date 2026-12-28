package com.example.demo.dto;
import jakarta.validation.constraints.*;
public record AttendanceRequest(
    @NotBlank @Size(max=20) String regNo,
    @NotNull @Min(1) Integer totalDays,
    @NotNull @Min(0) Integer daysPresent
) {}