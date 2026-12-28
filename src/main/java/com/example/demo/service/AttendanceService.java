package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.AttendanceRequest;
import com.example.demo.dto.AttendanceResponse;
import com.example.demo.entity.Attendance;
import com.example.demo.repository.AttendanceRepository;

@Service
public class AttendanceService {
    private final AttendanceRepository repository;

    public AttendanceService(AttendanceRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Attendance create(AttendanceRequest r) {
        String reg = r.regNo().trim();
        if (r.daysPresent() > r.totalDays())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Days present cannot exceed total days");
        if (repository.existsByRegNo(reg))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Attendance record already exists for this student");
        BigDecimal percentage = BigDecimal.valueOf(r.daysPresent()).multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(r.totalDays()), 2, RoundingMode.HALF_UP);
        return repository.save(new Attendance(reg, r.totalDays(), r.daysPresent(), percentage));
    }

    // GET - FETCH ALL ATTENDANCE RECORDS
    public List<AttendanceResponse> getAllAttendance() {
        return repository.findAll()
                .stream()
                .map(attendance -> new AttendanceResponse(
                        attendance.getAttendanceId(),
                        attendance.getRegNo(),
                        attendance.getTotalDays(),
                        attendance.getDaysPresent(),
                        attendance.getAttendancePercentage()))
                .collect(Collectors.toList());
    }
}