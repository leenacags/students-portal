package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Mark;
public interface MarkRepository extends JpaRepository<Mark, Long> {
    boolean existsByRegNoAndSubjectIdAndSemester(String regNo, String subjectId, Integer semester);
}