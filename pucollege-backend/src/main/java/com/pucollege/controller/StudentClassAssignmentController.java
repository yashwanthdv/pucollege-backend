package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.StudentClassAssignment;
import com.pucollege.service.StudentClassAssignmentService;

@RestController
@RequestMapping("/api/student-assignments")
@CrossOrigin("*")
public class StudentClassAssignmentController {

    @Autowired
    private StudentClassAssignmentService service;

    @PostMapping
    public StudentClassAssignment createAssignment(
            @RequestBody StudentClassAssignment assignment) {

        return service.saveAssignment(assignment);
    }

    @GetMapping
    public List<StudentClassAssignment> getAssignments() {

        return service.getAllAssignments();
    }
}