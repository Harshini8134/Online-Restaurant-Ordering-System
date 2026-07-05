package com.restaurant.dao;

import com.restaurant.pojo.User;
import java.util.List;

public interface UserDAO {
    
    // Create
    int registerUser(User user);
    
    // Read
    User getUserById(int userId);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    
    // Update
    int updateUser(User user);
    
    // Delete
    int deleteUser(int userId);
    
    // Authentication
    User authenticateUser(String email, String password);
}
