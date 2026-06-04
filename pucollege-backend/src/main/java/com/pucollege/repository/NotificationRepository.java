package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

}