package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.*;
import com.example.demo.entity.Attendance;
import com.example.demo.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AttendanceResponse> create(@Valid @RequestBody AttendanceRequest request) {
        Attendance a = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new AttendanceResponse(
                a.getAttendanceId(),
                a.getRegNo(),
                a.getTotalDays(),
                a.getDaysPresent(),
                a.getAttendancePercentage()));
    }

    // GET - DISPLAY ALL ATTENDANCE RECORDS
    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getAllAttendance() {
        return ResponseEntity.ok(service.getAllAttendance());
    }
}