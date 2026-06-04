package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}