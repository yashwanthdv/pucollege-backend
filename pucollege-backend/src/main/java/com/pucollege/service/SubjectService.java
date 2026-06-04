package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.Subject;
import com.pucollege.repository.SubjectRepository;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository repository;

    public Subject saveSubject(Subject subject) {
        return repository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return repository.findAll();
    }

    public Subject getSubjectById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteSubject(Long id) {
        repository.deleteById(id);
    }
}