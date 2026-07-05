package com.restaurant.dao;

import com.restaurant.pojo.Order;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {
    
    @Override
    public int placeOrder(Order order) {
        String query = "INSERT INTO orders (user_id, restaurant_id, total_amount, order_status, delivery_address, specialised_instructions, payment_method) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setBigDecimal(3, order.getTotalAmount());
            pstmt.setString(4, order.getOrderStatus().getValue());
            pstmt.setString(5, order.getDeliveryAddress());
            pstmt.setString(6, order.getSpecialisedInstructions());
            pstmt.setString(7, order.getPaymentMethod());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public Order getOrderById(int orderId) {
        String query = "SELECT * FROM orders WHERE order_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, orderId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToOrder(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<Order> getOrdersByUser(int userId) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    @Override
    public List<Order> getOrdersByRestaurant(int restaurantId) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders WHERE restaurant_id = ? ORDER BY order_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders ORDER BY order_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                orders.add(mapResultSetToOrder(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    @Override
    public List<Order> getOrdersByStatus(String orderStatus) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders WHERE order_status = ? ORDER BY order_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, orderStatus);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapResultSetToOrder(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    @Override
    public int updateOrder(Order order) {
        String query = "UPDATE orders SET total_amount=?, order_status=?, delivery_address=?, specialised_instructions=?, estimated_delivery_time=?, actual_delivery_time=?, payment_method=? WHERE order_id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setBigDecimal(1, order.getTotalAmount());
            pstmt.setString(2, order.getOrderStatus().getValue());
            pstmt.setString(3, order.getDeliveryAddress());
            pstmt.setString(4, order.getSpecialisedInstructions());
            pstmt.setTimestamp(5, order.getEstimatedDeliveryTime());
            pstmt.setTimestamp(6, order.getActualDeliveryTime());
            pstmt.setString(7, order.getPaymentMethod());
            pstmt.setInt(8, order.getOrderId());
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public int updateOrderStatus(int orderId, String status) {
        String query = "UPDATE orders SET order_status=? WHERE order_id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, orderId);
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public int cancelOrder(int orderId) {
        String query = "UPDATE orders SET order_status=? WHERE order_id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, Order.OrderStatus.CANCELLED.getValue());
            pstmt.setInt(2, orderId);
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    private Order mapResultSetToOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setRestaurantId(rs.getInt("restaurant_id"));
        order.setTotalAmount(rs.getBigDecimal("total_amount"));
        
        String statusValue = rs.getString("order_status");
        for (Order.OrderStatus status : Order.OrderStatus.values()) {
            if (status.getValue().equals(statusValue)) {
                order.setOrderStatus(status);
                break;
            }
        }
        
        order.setDeliveryAddress(rs.getString("delivery_address"));
        order.setSpecialisedInstructions(rs.getString("specialised_instructions"));
        order.setOrderDate(rs.getTimestamp("order_date"));
        order.setEstimatedDeliveryTime(rs.getTimestamp("estimated_delivery_time"));
        order.setActualDeliveryTime(rs.getTimestamp("actual_delivery_time"));
        order.setPaymentMethod(rs.getString("payment_method"));
        
        return order;
    }
}
