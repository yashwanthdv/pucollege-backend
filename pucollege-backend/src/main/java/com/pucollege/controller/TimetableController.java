package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.Timetable;
import com.pucollege.service.TimetableService;

@RestController
@RequestMapping("/api/timetables")
@CrossOrigin("*")
public class TimetableController {

    @Autowired
    private TimetableService service;

    @PostMapping
    public Timetable createTimetable(
            @RequestBody Timetable timetable) {

        return service.saveTimetable(timetable);
    }

    @GetMapping
    public List<Timetable> getTimetables() {

        return service.getAllTimetables();
    }

    @GetMapping("/{id}")
    public Timetable getTimetable(
            @PathVariable Long id) {

        return service.getTimetableById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTimetable(
            @PathVariable Long id) {

        service.deleteTimetable(id);

        return "Timetable deleted successfully";
    }
}