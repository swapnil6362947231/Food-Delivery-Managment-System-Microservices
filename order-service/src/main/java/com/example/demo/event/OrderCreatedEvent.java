package com.example.demo.event;


public class OrderCreatedEvent {

    private Long orderId;
    private String customerEmail;
    private String foodName;
    private Long restaurantId;
    private int quantity;
    private double totalPrice;

    public OrderCreatedEvent() {
    }

    public OrderCreatedEvent(
            Long orderId,
            String customerEmail,
            String foodName,
            Long restaurantId,
            int quantity,
            double totalPrice) {

        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.foodName = foodName;
        this.restaurantId = restaurantId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getFoodName() {
        return foodName;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
