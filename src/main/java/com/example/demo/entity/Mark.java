package com.example.demo.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "marks")
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mark_id")
    private Long markId;

    @Column(name = "reg_no", nullable = false, length = 20)
    private String regNo;

    @Column(name = "subject_id", nullable = false, length = 20)
    private String subjectId;

    @Column(nullable = false)
    private Integer semester;

    @Column(name = "internal_mark", precision = 5, scale = 2)
    private BigDecimal internalMark;

    @Column(name = "external_mark", precision = 5, scale = 2)
    private BigDecimal externalMark;

    @Column(name = "total_marks", precision = 5, scale = 2)
    private BigDecimal totalMarks;

    protected Mark() {
    }

    public Long getMarkId() { return markId; }
    public void setMarkId(Long markId) { this.markId = markId; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }

    public BigDecimal getInternalMark() { return internalMark; }
    public void setInternalMark(BigDecimal internalMark) { this.internalMark = internalMark; }

    public BigDecimal getExternalMark() { return externalMark; }
    public void setExternalMark(BigDecimal externalMark) { this.externalMark = externalMark; }

    public BigDecimal getTotalMarks() { return totalMarks; }
    public void setTotalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; }
}
