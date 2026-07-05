package com.restaurant.dao;

import com.restaurant.pojo.MenuItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuItemDAOImpl implements MenuItemDAO {
    
    @Override
    public int addMenuItem(MenuItem menuItem) {
        String query = "INSERT INTO menu_items (restaurant_id, item_name, description, price, is_available, category, image_url) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, menuItem.getRestaurantId());
            pstmt.setString(2, menuItem.getItemName());
            pstmt.setString(3, menuItem.getDescription());
            pstmt.setBigDecimal(4, menuItem.getPrice());
            pstmt.setBoolean(5, menuItem.isAvailable());
            pstmt.setString(6, menuItem.getCategory());
            pstmt.setString(7, menuItem.getImageUrl());
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public MenuItem getMenuItemById(int menuItemId) {
        String query = "SELECT * FROM menu_items WHERE menu_item_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, menuItemId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMenuItem(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<MenuItem> getMenuItemsByRestaurant(int restaurantId) {
        List<MenuItem> menuItems = new ArrayList<>();
        String query = "SELECT * FROM menu_items WHERE restaurant_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    menuItems.add(mapResultSetToMenuItem(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuItems;
    }
    
    @Override
    public List<MenuItem> getMenuItemsByCategory(int restaurantId, String category) {
        List<MenuItem> menuItems = new ArrayList<>();
        String query = "SELECT * FROM menu_items WHERE restaurant_id = ? AND category = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            pstmt.setString(2, category);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    menuItems.add(mapResultSetToMenuItem(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuItems;
    }
    
    @Override
    public List<MenuItem> getAvailableMenuItems(int restaurantId) {
        List<MenuItem> menuItems = new ArrayList<>();
        String query = "SELECT * FROM menu_items WHERE restaurant_id = ? AND is_available = true";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    menuItems.add(mapResultSetToMenuItem(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuItems;
    }
    
    @Override
    public int updateMenuItem(MenuItem menuItem) {
        String query = "UPDATE menu_items SET item_name=?, description=?, price=?, is_available=?, category=?, image_url=? WHERE menu_item_id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, menuItem.getItemName());
            pstmt.setString(2, menuItem.getDescription());
            pstmt.setBigDecimal(3, menuItem.getPrice());
            pstmt.setBoolean(4, menuItem.isAvailable());
            pstmt.setString(5, menuItem.getCategory());
            pstmt.setString(6, menuItem.getImageUrl());
            pstmt.setInt(7, menuItem.getMenuItemId());
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public int deleteMenuItem(int menuItemId) {
        String query = "DELETE FROM menu_items WHERE menu_item_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, menuItemId);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public List<String> getCategoriesByRestaurant(int restaurantId) {
        List<String> categories = new ArrayList<>();
        String query = "SELECT DISTINCT category FROM menu_items WHERE restaurant_id = ? AND category IS NOT NULL";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    categories.add(rs.getString("category"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }
    
    private MenuItem mapResultSetToMenuItem(ResultSet rs) throws SQLException {
        MenuItem menuItem = new MenuItem();
        menuItem.setMenuItemId(rs.getInt("menu_item_id"));
        menuItem.setRestaurantId(rs.getInt("restaurant_id"));
        menuItem.setItemName(rs.getString("item_name"));
        menuItem.setDescription(rs.getString("description"));
        menuItem.setPrice(rs.getBigDecimal("price"));
        menuItem.setAvailable(rs.getBoolean("is_available"));
        menuItem.setCategory(rs.getString("category"));
        menuItem.setImageUrl(rs.getString("image_url"));
        menuItem.setCreatedAt(rs.getTimestamp("created_at"));
        menuItem.setUpdatedAt(rs.getTimestamp("updated_at"));
        return menuItem;
    }
}
