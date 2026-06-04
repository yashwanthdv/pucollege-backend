package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.StudentFee;

public interface StudentFeeRepository
        extends JpaRepository<StudentFee, Long> {

}