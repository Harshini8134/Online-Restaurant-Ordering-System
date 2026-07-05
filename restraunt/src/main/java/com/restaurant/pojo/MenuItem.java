package com.restaurant.pojo;

import java.io.Serializable;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int menuItemId;
    private int restaurantId;
    private String itemName;
    private String description;
    private BigDecimal price;
    private boolean isAvailable;
    private String category;
    private String imageUrl;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // Constructors
    public MenuItem() {
    }
    
    public MenuItem(int restaurantId, String itemName, BigDecimal price) {
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.price = price;
        this.isAvailable = true;
    }
    
    public MenuItem(int menuItemId, int restaurantId, String itemName, String description, 
                   BigDecimal price, boolean isAvailable, String category, String imageUrl) {
        this.menuItemId = menuItemId;
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.description = description;
        this.price = price;
        this.isAvailable = isAvailable;
        this.category = category;
        this.imageUrl = imageUrl;
    }
    
    // Getters and Setters
    public int getMenuItemId() {
        return menuItemId;
    }
    
    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }
    
    public int getRestaurantId() {
        return restaurantId;
    }
    
    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "MenuItem{" +
                "menuItemId=" + menuItemId +
                ", itemName='" + itemName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
