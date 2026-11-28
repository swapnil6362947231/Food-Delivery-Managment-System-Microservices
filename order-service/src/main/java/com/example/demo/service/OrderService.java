package com.example.demo.service;




import org.springframework.stereotype.Service;
import com.example.demo.kafka.OrderProducer;
import com.example.demo.event.OrderCreatedEvent;

import com.example.demo.client.FoodResponse;
import com.example.demo.client.InventoryClient;
import com.example.demo.client.RestaurantClient;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderStatus;
import com.example.demo.kafka.OrderProducer;
import com.example.demo.repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestaurantClient restaurantClient;
    private final InventoryClient inventoryClient;
    private final OrderProducer orderProducer;

    public OrderService(
            OrderRepository orderRepository,
            RestaurantClient restaurantClient,
            InventoryClient inventoryClient,
            OrderProducer orderProducer) {

        this.orderRepository = orderRepository;
        this.restaurantClient = restaurantClient;
        this.inventoryClient = inventoryClient;
        this.orderProducer = orderProducer;
    }

    public Order createOrder(Order order) {

        // 1. Check restaurant
        restaurantClient.getRestaurantById(
                order.getRestaurantId()
        );

        // 2. Check food belongs to restaurant
        FoodResponse food = restaurantClient.getFoodByName(
                order.getRestaurantId(),
                order.getFoodName()
        );

        // 3. Check food availability
        if (!food.isAvailable()) {
            throw new RuntimeException(
                    "Food is currently unavailable"
            );
        }
        
        inventoryClient.reduceStock(
                order.getRestaurantId(),
                order.getFoodName(),
                order.getQuantity()
        );

        // 4. Calculate total price
        double totalPrice =
                food.getPrice() * order.getQuantity();

        order.setTotalPrice(totalPrice);

        // 5. Set order status
        order.setStatus(OrderStatus.PLACED);

        // 6. Save order
        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getCustomerEmail(),
                savedOrder.getFoodName(),
                savedOrder.getRestaurantId(),
                savedOrder.getQuantity(),
                savedOrder.getTotalPrice()
        );

        orderProducer.sendOrderCreatedEvent(event);

        return savedOrder;
    }

    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    public Order updateOrderStatus(Long id, String status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        try {

            OrderStatus newStatus =
                    OrderStatus.valueOf(status.toUpperCase());

            order.setStatus(newStatus);

            return orderRepository.save(order);

        } catch (IllegalArgumentException e) {

            throw new RuntimeException(
                    "Invalid order status"
            );
        }
    }

    public Object getRestaurant(Long id) {

        return restaurantClient.getRestaurantById(id);
    }
}