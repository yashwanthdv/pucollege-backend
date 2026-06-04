package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.Timetable;
import com.pucollege.repository.TimetableRepository;

@Service
public class TimetableService {

    @Autowired
    private TimetableRepository repository;

    public Timetable saveTimetable(Timetable timetable) {
        return repository.save(timetable);
    }

    public List<Timetable> getAllTimetables() {
        return repository.findAll();
    }

    public Timetable getTimetableById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteTimetable(Long id) {
        repository.deleteById(id);
    }
}