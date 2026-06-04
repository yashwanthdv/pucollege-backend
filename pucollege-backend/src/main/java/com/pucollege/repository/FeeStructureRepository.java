package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.FeeStructure;

public interface FeeStructureRepository
        extends JpaRepository<FeeStructure, Long> {

}