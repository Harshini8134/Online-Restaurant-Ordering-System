package com.restaurant.dao;

import com.restaurant.pojo.Restaurant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestaurantDAOImpl implements RestaurantDAO {
    
    @Override
    public int addRestaurant(Restaurant restaurant) {
        String query = "INSERT INTO restaurants (name, description, cuisine_type, email, phone, address, city, state, zipcode, country, opening_time, closing_time, is_active, image_url) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getDescription());
            pstmt.setString(3, restaurant.getCuisineType());
            pstmt.setString(4, restaurant.getEmail());
            pstmt.setString(5, restaurant.getPhone());
            pstmt.setString(6, restaurant.getAddress());
            pstmt.setString(7, restaurant.getCity());
            pstmt.setString(8, restaurant.getState());
            pstmt.setString(9, restaurant.getZipcode());
            pstmt.setString(10, restaurant.getCountry());
            pstmt.setTime(11, restaurant.getOpeningTime());
            pstmt.setTime(12, restaurant.getClosingTime());
            pstmt.setBoolean(13, restaurant.isActive());
            pstmt.setString(14, restaurant.getImageUrl());
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public Restaurant getRestaurantById(int restaurantId) {
        String query = "SELECT * FROM restaurants WHERE restaurant_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRestaurant(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                restaurants.add(mapResultSetToRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }
    
    @Override
    public List<Restaurant> getRestaurantsByCity(String city) {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE city = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, city);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    restaurants.add(mapResultSetToRestaurant(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }
    
    @Override
    public List<Restaurant> getRestaurantsByCuisine(String cuisineType) {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE cuisine_type = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, cuisineType);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    restaurants.add(mapResultSetToRestaurant(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }
    
    @Override
    public List<Restaurant> getActiveRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE is_active = true";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                restaurants.add(mapResultSetToRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }
    
    @Override
    public int updateRestaurant(Restaurant restaurant) {
        String query = "UPDATE restaurants SET name=?, description=?, cuisine_type=?, email=?, phone=?, address=?, city=?, state=?, zipcode=?, country=?, opening_time=?, closing_time=?, is_active=?, image_url=? WHERE restaurant_id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getDescription());
            pstmt.setString(3, restaurant.getCuisineType());
            pstmt.setString(4, restaurant.getEmail());
            pstmt.setString(5, restaurant.getPhone());
            pstmt.setString(6, restaurant.getAddress());
            pstmt.setString(7, restaurant.getCity());
            pstmt.setString(8, restaurant.getState());
            pstmt.setString(9, restaurant.getZipcode());
            pstmt.setString(10, restaurant.getCountry());
            pstmt.setTime(11, restaurant.getOpeningTime());
            pstmt.setTime(12, restaurant.getClosingTime());
            pstmt.setBoolean(13, restaurant.isActive());
            pstmt.setString(14, restaurant.getImageUrl());
            pstmt.setInt(15, restaurant.getRestaurantId());
            
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    @Override
    public int deleteRestaurant(int restaurantId) {
        String query = "DELETE FROM restaurants WHERE restaurant_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, restaurantId);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    private Restaurant mapResultSetToRestaurant(ResultSet rs) throws SQLException {
        Restaurant restaurant = new Restaurant();
        restaurant.setRestaurantId(rs.getInt("restaurant_id"));
        restaurant.setName(rs.getString("name"));
        restaurant.setDescription(rs.getString("description"));
        restaurant.setCuisineType(rs.getString("cuisine_type"));
        restaurant.setEmail(rs.getString("email"));
        restaurant.setPhone(rs.getString("phone"));
        restaurant.setAddress(rs.getString("address"));
        restaurant.setCity(rs.getString("city"));
        restaurant.setState(rs.getString("state"));
        restaurant.setZipcode(rs.getString("zipcode"));
        restaurant.setCountry(rs.getString("country"));
        restaurant.setOpeningTime(rs.getTime("opening_time"));
        restaurant.setClosingTime(rs.getTime("closing_time"));
        restaurant.setActive(rs.getBoolean("is_active"));
        restaurant.setImageUrl(rs.getString("image_url"));
        restaurant.setCreatedAt(rs.getTimestamp("created_at"));
        restaurant.setUpdatedAt(rs.getTimestamp("updated_at"));
        return restaurant;
    }
}
