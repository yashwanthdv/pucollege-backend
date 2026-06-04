package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.Timetable;

public interface TimetableRepository
        extends JpaRepository<Timetable, Long> {

}