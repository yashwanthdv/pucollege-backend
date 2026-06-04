package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.StudentFee;
import com.pucollege.service.StudentFeeService;

@RestController
@RequestMapping("/api/student-fees")
@CrossOrigin("*")
public class StudentFeeController {

    @Autowired
    private StudentFeeService service;

    @PostMapping
    public StudentFee createStudentFee(
            @RequestBody StudentFee studentFee) {

        return service.saveStudentFee(studentFee);
    }

    @GetMapping
    public List<StudentFee> getStudentFees() {

        return service.getAllStudentFees();
    }

    @GetMapping("/{id}")
    public StudentFee getStudentFee(
            @PathVariable Long id) {

        return service.getStudentFeeById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudentFee(
            @PathVariable Long id) {

        service.deleteStudentFee(id);

        return "Student Fee deleted successfully";
    }
}