package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.Attendance;
import com.pucollege.repository.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repository;

    public Attendance saveAttendance(
            Attendance attendance) {

        return repository.save(attendance);
    }

    public List<Attendance> getAllAttendance() {

        return repository.findAll();
    }

    public Attendance getAttendanceById(Long id) {

        return repository.findById(id).orElse(null);
    }

    public void deleteAttendance(Long id) {

        repository.deleteById(id);
    }
}