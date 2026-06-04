package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.StudentClassAssignment;
import com.pucollege.repository.StudentClassAssignmentRepository;

@Service
public class StudentClassAssignmentService {

    @Autowired
    private StudentClassAssignmentRepository repository;

    public StudentClassAssignment saveAssignment(
            StudentClassAssignment assignment) {

        return repository.save(assignment);
    }

    public List<StudentClassAssignment> getAllAssignments() {

        return repository.findAll();
    }
}