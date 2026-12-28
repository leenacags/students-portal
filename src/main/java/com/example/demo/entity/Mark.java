package com.example.demo.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;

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

    protected Mark() {}
    public Mark(String regNo, String subjectId, Integer semester, BigDecimal internalMark,
            BigDecimal externalMark, BigDecimal totalMarks) {
        this.regNo=regNo; this.subjectId=subjectId; this.semester=semester;
        this.internalMark=internalMark; this.externalMark=externalMark; this.totalMarks=totalMarks;
    }
    public Long getMarkId(){return markId;}
    public String getRegNo(){return regNo;}
    public String getSubjectId(){return subjectId;}
    public Integer getSemester(){return semester;}
    public BigDecimal getInternalMark(){return internalMark;}
    public BigDecimal getExternalMark(){return externalMark;}
    public BigDecimal getTotalMarks(){return totalMarks;}
}