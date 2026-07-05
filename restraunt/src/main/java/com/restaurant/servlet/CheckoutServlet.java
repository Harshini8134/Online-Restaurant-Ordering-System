package com.restaurant.servlet;

import com.restaurant.dao.*;
import com.restaurant.pojo.Order;
import com.restaurant.pojo.OrderItem;
import com.restaurant.servlet.CartServlet.CartItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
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
        
        request.getRequestDispatcher("/jsp/checkout.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        int userId = (Integer) session.getAttribute("userId");
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        String deliveryAddress = request.getParameter("deliveryAddress");
        String specialInstructions = request.getParameter("specialInstructions");
        String paymentMethod = request.getParameter("paymentMethod");
        
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/viewCart");
            return;
        }
        
        // Calculate total amount
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CartItem item : cart.values()) {
            totalAmount = totalAmount.add(item.getSubtotal());
        }
        
        // Create order
        Order order = new Order(userId, restaurantId, totalAmount, deliveryAddress);
        order.setSpecialisedInstructions(specialInstructions);
        order.setPaymentMethod(paymentMethod);
        
        int orderId = orderDAO.placeOrder(order);
        
        if (orderId > 0) {
            // Add order items
            for (CartItem item : cart.values()) {
                OrderItem orderItem = new OrderItem(orderId, item.getMenuItemId(), 
                                                   item.getQuantity(), item.getPrice());
                orderItemDAO.addOrderItem(orderItem);
            }
            
            // Clear cart
            session.removeAttribute("cart");
            
            // Redirect to order confirmation
            request.setAttribute("orderId", orderId);
            request.setAttribute("totalAmount", totalAmount);
            request.getRequestDispatcher("/jsp/orderConfirmation.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "Failed to place order. Please try again.");
            request.getRequestDispatcher("/jsp/checkout.jsp").forward(request, response);
        }
    }
}
