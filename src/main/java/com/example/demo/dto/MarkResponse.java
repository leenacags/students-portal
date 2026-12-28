package com.example.demo.dto;
import java.math.BigDecimal;
public record MarkResponse(Long markId, String regNo, String subjectId, Integer semester,
    BigDecimal internalMark, BigDecimal externalMark, BigDecimal totalMarks) {}