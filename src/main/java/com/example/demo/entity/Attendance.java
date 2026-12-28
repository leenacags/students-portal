package com.example.demo.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendance_id")
    private Long attendanceId;
    @Column(name = "reg_no", nullable = false, unique = true, length = 20)
    private String regNo;
    @Column(name = "total_days", nullable = false)
    private Integer totalDays;
    @Column(name = "days_present", nullable = false)
    private Integer daysPresent;
    @Column(name = "attendance_percentage", precision = 5, scale = 2)
    private BigDecimal attendancePercentage;

    protected Attendance() {}
    public Attendance(String regNo, Integer totalDays, Integer daysPresent, BigDecimal attendancePercentage) {
        this.regNo=regNo; this.totalDays=totalDays; this.daysPresent=daysPresent;
        this.attendancePercentage=attendancePercentage;
    }
    public Long getAttendanceId(){return attendanceId;}
    public String getRegNo(){return regNo;}
    public Integer getTotalDays(){return totalDays;}
    public Integer getDaysPresent(){return daysPresent;}
    public BigDecimal getAttendancePercentage(){return attendancePercentage;}
}