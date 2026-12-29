package com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SubjectRequest(
    @NotBlank @Size(max = 20) String subjectId,
    @NotBlank @Size(max = 100) String subjectName,
    @NotBlank @Size(max = 100) String staffName,
    @NotNull @Min(1) @Max(8) Integer semester
) {}
