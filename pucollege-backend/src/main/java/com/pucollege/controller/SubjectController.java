package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.Subject;
import com.pucollege.service.SubjectService;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin("*")
public class SubjectController {

    @Autowired
    private SubjectService service;

    @PostMapping
    public Subject createSubject(@RequestBody Subject subject) {
        return service.saveSubject(subject);
    }

    @GetMapping
    public List<Subject> getSubjects() {
        return service.getAllSubjects();
    }

    @GetMapping("/{id}")
    public Subject getSubject(@PathVariable Long id) {
        return service.getSubjectById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteSubject(@PathVariable Long id) {
        service.deleteSubject(id);
        return "Subject deleted successfully";
    }
}