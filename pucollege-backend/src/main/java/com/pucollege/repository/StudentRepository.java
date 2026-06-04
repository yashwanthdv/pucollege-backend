package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pucollege.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}