package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.ClassRoom;

public interface ClassRoomRepository extends JpaRepository<ClassRoom, Long> {

}