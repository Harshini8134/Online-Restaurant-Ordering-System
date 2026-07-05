package com.restaurant.pojo;

import java.io.Serializable;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Order implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum OrderStatus {
        PENDING("Pending"),
        CONFIRMED("Confirmed"),
        PREPARING("Preparing"),
        READY("Ready"),
        DELIVERED("Delivered"),
        CANCELLED("Cancelled");
        
        private final String value;
        
        OrderStatus(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
    }
    
    private int orderId;
    private int userId;
    private int restaurantId;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private String deliveryAddress;
    private String specialisedInstructions;
    private Timestamp orderDate;
    private Timestamp estimatedDeliveryTime;
    private Timestamp actualDeliveryTime;
    private String paymentMethod;
    
    // Constructors
    public Order() {
        this.orderStatus = OrderStatus.PENDING;
    }
    
    public Order(int userId, int restaurantId, BigDecimal totalAmount, String deliveryAddress) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.totalAmount = totalAmount;
        this.deliveryAddress = deliveryAddress;
        this.orderStatus = OrderStatus.PENDING;
    }
    
    public Order(int orderId, int userId, int restaurantId, BigDecimal totalAmount, 
                OrderStatus orderStatus, String deliveryAddress, String specialisedInstructions,
                Timestamp orderDate) {
        this.orderId = orderId;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.deliveryAddress = deliveryAddress;
        this.specialisedInstructions = specialisedInstructions;
        this.orderDate = orderDate;
    }
    
    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }
    
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public int getRestaurantId() {
        return restaurantId;
    }
    
    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public OrderStatus getOrderStatus() {
        return orderStatus;
    }
    
    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
    
    public String getDeliveryAddress() {
        return deliveryAddress;
    }
    
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
    
    public String getSpecialisedInstructions() {
        return specialisedInstructions;
    }
    
    public void setSpecialisedInstructions(String specialisedInstructions) {
        this.specialisedInstructions = specialisedInstructions;
    }
    
    public Timestamp getOrderDate() {
        return orderDate;
    }
    
    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }
    
    public Timestamp getEstimatedDeliveryTime() {
        return estimatedDeliveryTime;
    }
    
    public void setEstimatedDeliveryTime(Timestamp estimatedDeliveryTime) {
        this.estimatedDeliveryTime = estimatedDeliveryTime;
    }
    
    public Timestamp getActualDeliveryTime() {
        return actualDeliveryTime;
    }
    
    public void setActualDeliveryTime(Timestamp actualDeliveryTime) {
        this.actualDeliveryTime = actualDeliveryTime;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", userId=" + userId +
                ", restaurantId=" + restaurantId +
                ", totalAmount=" + totalAmount +
                ", orderStatus=" + orderStatus +
                ", orderDate=" + orderDate +
                '}';
    }
}
