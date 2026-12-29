package com.example.demo.controller;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.*;
import com.example.demo.entity.Mark;
import com.example.demo.service.MarkService;
@RestController
@RequestMapping("/api/marks")
public class MarkController {
    private final MarkService service;
    public MarkController(MarkService service){this.service=service;}
    @PostMapping
    public ResponseEntity<MarkResponse> create(@Valid @RequestBody MarkRequest request){
        Mark m=service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(m));
    }
    @GetMapping
    public ResponseEntity<List<MarkResponse>> getAll(){
        List<MarkResponse> marks=service.getAllMarks().stream()
            .map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(marks);
    }
    private MarkResponse toResponse(Mark m){
        return new MarkResponse(m.getMarkId(),m.getRegNo(),m.getSubjectId(),m.getSemester(),
            m.getInternalMark(),m.getExternalMark(),m.getTotalMarks());
    }
}
