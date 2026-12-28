package com.example.demo.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table(name = "assignments")
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private Long assignmentId;

    @Column(name = "reg_no", nullable = false, length = 20)
    private String regNo;
    @Column(name = "subject_id", nullable = false, length = 20)
    private String subjectId;
    @Column(nullable = false)
    private Integer semester;
    @Column(name = "total_assignments")
    private Integer totalAssignments;
    @Column(name = "completed_assignments")
    private Integer completedAssignments;
    @Column(name = "not_completed_assignments")
    private Integer notCompletedAssignments;
    @Column(precision = 5, scale = 2)
    private BigDecimal mark;

    protected Assignment() {}
    public Assignment(String regNo, String subjectId, Integer semester, Integer totalAssignments,
            Integer completedAssignments, Integer notCompletedAssignments, BigDecimal mark) {
        this.regNo=regNo; this.subjectId=subjectId; this.semester=semester;
        this.totalAssignments=totalAssignments; this.completedAssignments=completedAssignments;
        this.notCompletedAssignments=notCompletedAssignments; this.mark=mark;
    }
    public Long getAssignmentId(){return assignmentId;}
    public String getRegNo(){return regNo;}
    public String getSubjectId(){return subjectId;}
    public Integer getSemester(){return semester;}
    public Integer getTotalAssignments(){return totalAssignments;}
    public Integer getCompletedAssignments(){return completedAssignments;}
    public Integer getNotCompletedAssignments(){return notCompletedAssignments;}
    public BigDecimal getMark(){return mark;}
}