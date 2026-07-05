package com.restaurant.servlet;

import com.restaurant.dao.RestaurantDAO;
import com.restaurant.dao.RestaurantDAOImpl;
import com.restaurant.pojo.Restaurant;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private RestaurantDAO restaurantDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        restaurantDAO = new RestaurantDAOImpl();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String city = request.getParameter("city");
        String cuisine = request.getParameter("cuisine");
        
        List<Restaurant> restaurants;
        
        if (city != null && !city.isEmpty()) {
            restaurants = restaurantDAO.getRestaurantsByCity(city);
        } else if (cuisine != null && !cuisine.isEmpty()) {
            restaurants = restaurantDAO.getRestaurantsByCuisine(cuisine);
        } else {
            restaurants = restaurantDAO.getActiveRestaurants();
        }
        
        request.setAttribute("restaurants", restaurants);
        request.getRequestDispatcher("/jsp/home.jsp").forward(request, response);
    }
}
