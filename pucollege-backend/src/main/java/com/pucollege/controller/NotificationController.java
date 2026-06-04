package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.Notification;
import com.pucollege.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping
    public Notification createNotification(
            @RequestBody Notification notification) {

        return service.saveNotification(notification);
    }

    @GetMapping
    public List<Notification> getNotifications() {

        return service.getAllNotifications();
    }

    @GetMapping("/{id}")
    public Notification getNotification(
            @PathVariable Long id) {

        return service.getNotificationById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(
            @PathVariable Long id) {

        service.deleteNotification(id);

        return "Notification deleted successfully";
    }
}