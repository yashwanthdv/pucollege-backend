package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.WeeklyMark;

public interface WeeklyMarkRepository
        extends JpaRepository<WeeklyMark, Long> {

}