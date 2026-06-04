package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.Attendance;
import com.pucollege.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin("*")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping
    public Attendance createAttendance(
            @RequestBody Attendance attendance) {

        return service.saveAttendance(attendance);
    }

    @GetMapping
    public List<Attendance> getAttendance() {

        return service.getAllAttendance();
    }

    @GetMapping("/{id}")
    public Attendance getAttendanceById(
            @PathVariable Long id) {

        return service.getAttendanceById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteAttendance(
            @PathVariable Long id) {

        service.deleteAttendance(id);

        return "Attendance deleted successfully";
    }
}