package com.example.demo.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.SubjectRequest;
import com.example.demo.entity.Subject;
import com.example.demo.repository.SubjectRepository;

@Service
public class SubjectService {

    private final SubjectRepository repository;

    public SubjectService(SubjectRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Subject create(SubjectRequest request) {
        String subjectId = request.subjectId().trim();

        if (repository.existsById(subjectId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Subject ID already exists");
        }

        return repository.save(new Subject(
            subjectId,
            request.subjectName().trim(),
            request.staffName().trim(),
            request.semester()
        ));
    }

    @Transactional(readOnly = true)
    public java.util.List<Subject> getAllSubjects() {
        return repository.findAll();
    }
}
