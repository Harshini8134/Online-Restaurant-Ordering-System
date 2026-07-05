package com.restaurant.servlet;

import com.restaurant.dao.OrderDAO;
import com.restaurant.dao.OrderDAOImpl;
import com.restaurant.dao.OrderItemDAO;
import com.restaurant.dao.OrderItemDAOImpl;
import com.restaurant.pojo.Order;
import com.restaurant.pojo.OrderItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/orderHistory")
public class OrderHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private OrderDAO orderDAO;
    private OrderItemDAO orderItemDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        int userId = (Integer) session.getAttribute("userId");
        
        String orderId = request.getParameter("orderId");
        
        if (orderId != null && !orderId.isEmpty()) {
            // View specific order
            Order order = orderDAO.getOrderById(Integer.parseInt(orderId));
            List<OrderItem> orderItems = orderItemDAO.getOrderItemsByOrder(Integer.parseInt(orderId));
            
            request.setAttribute("order", order);
            request.setAttribute("orderItems", orderItems);
            request.getRequestDispatcher("/jsp/orderDetails.jsp").forward(request, response);
        } else {
            // View all orders for the user
            List<Order> orders = orderDAO.getOrdersByUser(userId);
            request.setAttribute("orders", orders);
            request.getRequestDispatcher("/jsp/orderHistory.jsp").forward(request, response);
        }
    }
}
