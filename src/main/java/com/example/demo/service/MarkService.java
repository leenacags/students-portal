package com.example.demo.service;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.demo.dto.MarkRequest;
import com.example.demo.entity.Mark;
import com.example.demo.repository.MarkRepository;
@Service
public class MarkService {
    private final MarkRepository repository;
    public MarkService(MarkRepository repository){this.repository=repository;}
    @Transactional
    public Mark create(MarkRequest r){
        String reg=r.regNo().trim(), subject=r.subjectId().trim();
        if(repository.existsByRegNoAndSubjectIdAndSemester(reg,subject,r.semester()))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Marks already exist for this student, subject and semester");
        BigDecimal totalMarks = r.internalMark().add(r.externalMark());
        return repository.save(new Mark(reg,subject,r.semester(),r.internalMark(),r.externalMark(),totalMarks));
    }
    @Transactional(readOnly = true)
    public List<Mark> getAllMarks(){
        return repository.findAll();
    }
}
