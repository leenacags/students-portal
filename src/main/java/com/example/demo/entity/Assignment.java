package com.example.demo.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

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

    protected Assignment() {
    }

    public Long getAssignmentId() { return assignmentId; }
    public void setAssignmentId(Long assignmentId) { this.assignmentId = assignmentId; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }

    public Integer getTotalAssignments() { return totalAssignments; }
    public void setTotalAssignments(Integer totalAssignments) { this.totalAssignments = totalAssignments; }

    public Integer getCompletedAssignments() { return completedAssignments; }
    public void setCompletedAssignments(Integer completedAssignments) { this.completedAssignments = completedAssignments; }

    public Integer getNotCompletedAssignments() { return notCompletedAssignments; }
    public void setNotCompletedAssignments(Integer notCompletedAssignments) { this.notCompletedAssignments = notCompletedAssignments; }

    public BigDecimal getMark() { return mark; }
    public void setMark(BigDecimal mark) { this.mark = mark; }
}
