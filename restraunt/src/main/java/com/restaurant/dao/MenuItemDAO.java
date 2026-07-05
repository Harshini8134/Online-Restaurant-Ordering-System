package com.restaurant.dao;

import com.restaurant.pojo.MenuItem;
import java.util.List;

public interface MenuItemDAO {
    
    // Create
    int addMenuItem(MenuItem menuItem);
    
    // Read
    MenuItem getMenuItemById(int menuItemId);
    List<MenuItem> getMenuItemsByRestaurant(int restaurantId);
    List<MenuItem> getMenuItemsByCategory(int restaurantId, String category);
    List<MenuItem> getAvailableMenuItems(int restaurantId);
    
    // Update
    int updateMenuItem(MenuItem menuItem);
    
    // Delete
    int deleteMenuItem(int menuItemId);
    
    // Get all categories for a restaurant
    List<String> getCategoriesByRestaurant(int restaurantId);
}
