package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @Column(name = "reg_no", nullable = false, length = 30)
    private String regNo;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 254)
    private String email;

    @Column(nullable = false, length = 60)
    private String password;

    @Column(name = "current_semester", nullable = false)
    private Integer currentSemester;

    @Column(nullable = false, length = 100)
    private String department;

    @Column(name = "student_type", nullable = false, length = 50)
    private String studentType;

    protected Student() {
    }

    public Student(String regNo, String name, String email, String password,
                   Integer currentSemester, String department, String studentType) {
        this.regNo = regNo;
        this.name = name;
        this.email = email;
        this.password = password;
        this.currentSemester = currentSemester;
        this.department = department;
        this.studentType = studentType;
    }

    public String getRegNo() { return regNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Integer getCurrentSemester() { return currentSemester; }
    public String getDepartment() { return department; }
    public String getStudentType() { return studentType; }
}
