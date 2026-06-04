package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.TeacherSubjectAllocation;
import com.pucollege.service.TeacherSubjectAllocationService;

@RestController
@RequestMapping("/api/allocations")
@CrossOrigin("*")
public class TeacherSubjectAllocationController {

    @Autowired
    private TeacherSubjectAllocationService service;

    @PostMapping
    public TeacherSubjectAllocation createAllocation(
            @RequestBody TeacherSubjectAllocation allocation) {

        return service.saveAllocation(allocation);
    }

    @GetMapping
    public List<TeacherSubjectAllocation> getAllocations() {

        return service.getAllAllocations();
    }
}