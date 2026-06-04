package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pucollege.entity.TeacherSubjectAllocation;

public interface TeacherSubjectAllocationRepository
        extends JpaRepository<TeacherSubjectAllocation, Long> {

}