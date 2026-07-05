package com.restaurant.dao;

import com.restaurant.pojo.Restaurant;
import java.util.List;

public interface RestaurantDAO {
    
    // Create
    int addRestaurant(Restaurant restaurant);
    
    // Read
    Restaurant getRestaurantById(int restaurantId);
    List<Restaurant> getAllRestaurants();
    List<Restaurant> getRestaurantsByCity(String city);
    List<Restaurant> getRestaurantsByCuisine(String cuisineType);
    List<Restaurant> getActiveRestaurants();
    
    // Update
    int updateRestaurant(Restaurant restaurant);
    
    // Delete
    int deleteRestaurant(int restaurantId);
}
