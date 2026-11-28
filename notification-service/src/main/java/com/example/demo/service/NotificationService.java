package com.example.demo.service;


import com.example.demo.event.OrderCreatedEvent;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

  public void sendOrderNotification(OrderCreatedEvent event) {

        System.out.println("========== ORDER NOTIFICATION ==========");

        System.out.println(
                "Notification sent to: "
                        + event.getCustomerEmail()
        );

        System.out.println(
                "Order #" + event.getOrderId()
                        + " for "
                        + event.getFoodName()
                        + " has been placed successfully."
        );

        System.out.println(
                "Quantity: " + event.getQuantity()
        );

        System.out.println(
                "Total Price: ₹" + event.getTotalPrice()
        );

        System.out.println("========================================");
    } 
	
	
	
	
}