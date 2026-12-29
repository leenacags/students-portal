package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @Column(name = "subject_id", nullable = false, length = 20)
    private String subjectId;

    @Column(name = "subject_name", nullable = false, length = 100)
    private String subjectName;

    @Column(name = "staff_name", nullable = false, length = 100)
    private String staffName;

    @Column(nullable = false)
    private Integer semester;

    protected Subject() {}

    public Subject(String subjectId, String subjectName, String staffName, Integer semester) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.staffName = staffName;
        this.semester = semester;
    }

    public String getSubjectId() { return subjectId; }
    public String getSubjectName() { return subjectName; }
    public String getStaffName() { return staffName; }
    public Integer getSemester() { return semester; }
}
