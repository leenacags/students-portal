package com.example.demo.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;
public record AssignmentRequest(
    @NotBlank @Size(max=20) String regNo,
    @NotBlank @Size(max=20) String subjectId,
    @NotNull @Min(1) @Max(8) Integer semester,
    @NotNull @Min(0) Integer totalAssignments,
    @NotNull @Min(0) Integer completedAssignments,
    @DecimalMin("0.00") @Digits(integer=3,fraction=2) BigDecimal mark
) {}