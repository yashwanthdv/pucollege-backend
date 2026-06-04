package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.StudentClassAssignment;

public interface StudentClassAssignmentRepository
        extends JpaRepository<StudentClassAssignment, Long> {

}