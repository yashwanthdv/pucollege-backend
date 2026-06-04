package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.StudentFee;
import com.pucollege.repository.StudentFeeRepository;

@Service
public class StudentFeeService {

    @Autowired
    private StudentFeeRepository repository;

    public StudentFee saveStudentFee(StudentFee studentFee) {
        return repository.save(studentFee);
    }

    public List<StudentFee> getAllStudentFees() {
        return repository.findAll();
    }

    public StudentFee getStudentFeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteStudentFee(Long id) {
        repository.deleteById(id);
    }
}