package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pucollege.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

}