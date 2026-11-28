package com.example.demo.controller;


import org.springframework.web.bind.annotation.*;

import com.example.demo.event.OrderCreatedEvent;
import com.example.demo.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public String sendNotification(
            @RequestBody OrderCreatedEvent event) {

        notificationService.sendOrderNotification(event);

        return "Notification sent successfully";
    }
}
