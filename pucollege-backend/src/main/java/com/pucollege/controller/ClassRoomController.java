package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.ClassRoom;
import com.pucollege.service.ClassRoomService;

@RestController
@RequestMapping("/api/classrooms")
@CrossOrigin("*")
public class ClassRoomController {

    @Autowired
    private ClassRoomService service;

    @PostMapping
    public ClassRoom createClassRoom(
            @RequestBody ClassRoom classRoom) {

        return service.saveClassRoom(classRoom);
    }

    @GetMapping
    public List<ClassRoom> getClassRooms() {

        return service.getAllClassRooms();
    }

    @GetMapping("/{id}")
    public ClassRoom getClassRoom(
            @PathVariable Long id) {

        return service.getClassRoomById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteClassRoom(
            @PathVariable Long id) {

        service.deleteClassRoom(id);

        return "ClassRoom deleted successfully";
    }
}