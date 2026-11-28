package com.example.demo.kafka;

import com.example.demo.event.OrderCreatedEvent;
import com.example.demo.service.NotificationService;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderConsumer {

    private final NotificationService notificationService;

    private final Set<Long> processedOrderIds =
            ConcurrentHashMap.newKeySet();

    public OrderConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RetryableTopic(attempts = "3")
    @KafkaListener(
            topics = "order-created",
            groupId = "notification-group"
    )
    public void consumeOrderCreated(OrderCreatedEvent event) {

        Long orderId = event.getOrderId();

        if (processedOrderIds.contains(orderId)) {

            System.out.println(
                    "Duplicate event ignored for Order #" + orderId
            );

            return;
        }

        notificationService.sendOrderNotification(event);

        processedOrderIds.add(orderId);
    }
}