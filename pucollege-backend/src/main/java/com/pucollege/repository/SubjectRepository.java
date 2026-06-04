package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

}