package com.example.demo.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;
public record MarkRequest(
    @NotBlank @Size(max=20) String regNo,
    @NotBlank @Size(max=20) String subjectId,
    @NotNull @Min(1) @Max(8) Integer semester,
    @NotNull @DecimalMin("0.00") @Digits(integer=3,fraction=2) BigDecimal internalMark,
    @NotNull @DecimalMin("0.00") @Digits(integer=3,fraction=2) BigDecimal externalMark
) {}
