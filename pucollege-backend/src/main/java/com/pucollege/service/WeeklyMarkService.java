package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.WeeklyMark;
import com.pucollege.repository.WeeklyMarkRepository;

@Service
public class WeeklyMarkService {

    @Autowired
    private WeeklyMarkRepository repository;

    public WeeklyMark saveWeeklyMark(
            WeeklyMark weeklyMark) {

        return repository.save(weeklyMark);
    }

    public List<WeeklyMark> getAllWeeklyMarks() {

        return repository.findAll();
    }

    public WeeklyMark getWeeklyMarkById(Long id) {

        return repository.findById(id).orElse(null);
    }

    public void deleteWeeklyMark(Long id) {

        repository.deleteById(id);
    }
}