package com.restaurant.dao;

import com.restaurant.pojo.Order;
import java.util.List;

public interface OrderDAO {
    
    // Create
    int placeOrder(Order order);
    
    // Read
    Order getOrderById(int orderId);
    List<Order> getOrdersByUser(int userId);
    List<Order> getOrdersByRestaurant(int restaurantId);
    List<Order> getAllOrders();
    List<Order> getOrdersByStatus(String orderStatus);
    
    // Update
    int updateOrder(Order order);
    int updateOrderStatus(int orderId, String status);
    
    // Delete
    int cancelOrder(int orderId);
}
