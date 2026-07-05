package com.restaurant.servlet;

import com.restaurant.dao.MenuItemDAO;
import com.restaurant.dao.MenuItemDAOImpl;
import com.restaurant.dao.RestaurantDAO;
import com.restaurant.dao.RestaurantDAOImpl;
import com.restaurant.pojo.MenuItem;
import com.restaurant.pojo.Restaurant;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/menu")
public class RestaurantMenuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private MenuItemDAO menuItemDAO;
    private RestaurantDAO restaurantDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        menuItemDAO = new MenuItemDAOImpl();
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
        
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        
        Restaurant restaurant = restaurantDAO.getRestaurantById(restaurantId);
        List<MenuItem> menuItems = menuItemDAO.getAvailableMenuItems(restaurantId);
        List<String> categories = menuItemDAO.getCategoriesByRestaurant(restaurantId);
        
        request.setAttribute("restaurant", restaurant);
        request.setAttribute("menuItems", menuItems);
        request.setAttribute("categories", categories);
        
        request.getRequestDispatcher("/jsp/menu.jsp").forward(request, response);
    }
}
