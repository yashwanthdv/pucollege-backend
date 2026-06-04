package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.WeeklyMark;
import com.pucollege.service.WeeklyMarkService;

@RestController
@RequestMapping("/api/weekly-marks")
@CrossOrigin("*")
public class WeeklyMarkController {

    @Autowired
    private WeeklyMarkService service;

    @PostMapping
    public WeeklyMark createWeeklyMark(
            @RequestBody WeeklyMark weeklyMark) {

        return service.saveWeeklyMark(weeklyMark);
    }

    @GetMapping
    public List<WeeklyMark> getWeeklyMarks() {

        return service.getAllWeeklyMarks();
    }

    @GetMapping("/{id}")
    public WeeklyMark getWeeklyMarkById(
            @PathVariable Long id) {

        return service.getWeeklyMarkById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteWeeklyMark(
            @PathVariable Long id) {

        service.deleteWeeklyMark(id);

        return "Weekly Mark deleted successfully";
    }
}