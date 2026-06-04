package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.ClassRoom;
import com.pucollege.repository.ClassRoomRepository;

@Service
public class ClassRoomService {

    @Autowired
    private ClassRoomRepository repository;

    public ClassRoom saveClassRoom(ClassRoom classRoom) {
        return repository.save(classRoom);
    }

    public List<ClassRoom> getAllClassRooms() {
        return repository.findAll();
    }

    public ClassRoom getClassRoomById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteClassRoom(Long id) {
        repository.deleteById(id);
    }
}