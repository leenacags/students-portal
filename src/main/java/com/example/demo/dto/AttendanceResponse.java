package com.example.demo.dto;
import java.math.BigDecimal;
public record AttendanceResponse(Long attendanceId, String regNo, Integer totalDays,
    Integer daysPresent, BigDecimal attendancePercentage) {}