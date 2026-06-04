package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.Teacher;
import com.pucollege.service.TeacherService;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin("*")
public class TeacherController {

    @Autowired
    private TeacherService service;

    @PostMapping
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        return service.saveTeacher(teacher);
    }

    @GetMapping
    public List<Teacher> getTeachers() {
        return service.getAllTeachers();
    }

    @GetMapping("/{id}")
    public Teacher getTeacher(@PathVariable Long id) {
        return service.getTeacherById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        service.deleteTeacher(id);
        return "Teacher deleted successfully";
    }
}