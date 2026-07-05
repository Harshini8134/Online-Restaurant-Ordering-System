package com.restaurant.dao;

import com.restaurant.pojo.OrderItem;
import java.util.List;

public interface OrderItemDAO {
    
    // Create
    int addOrderItem(OrderItem orderItem);
    
    // Read
    OrderItem getOrderItemById(int orderItemId);
    List<OrderItem> getOrderItemsByOrder(int orderId);
    
    // Update
    int updateOrderItem(OrderItem orderItem);
    
    // Delete
    int removeOrderItem(int orderItemId);
    int removeAllOrderItems(int orderId);
}
