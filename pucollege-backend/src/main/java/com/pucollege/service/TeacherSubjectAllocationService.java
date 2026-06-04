package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.TeacherSubjectAllocation;
import com.pucollege.repository.TeacherSubjectAllocationRepository;

@Service
public class TeacherSubjectAllocationService {

    @Autowired
    private TeacherSubjectAllocationRepository repository;

    public TeacherSubjectAllocation saveAllocation(
            TeacherSubjectAllocation allocation) {

        return repository.save(allocation);
    }

    public List<TeacherSubjectAllocation> getAllAllocations() {

        return repository.findAll();
    }
}