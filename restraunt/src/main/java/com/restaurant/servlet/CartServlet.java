package com.restaurant.servlet;

import com.restaurant.pojo.MenuItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        int menuItemId = Integer.parseInt(request.getParameter("menuItemId"));
        String itemName = request.getParameter("itemName");
        BigDecimal price = new BigDecimal(request.getParameter("price"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }
        
        if ("add".equals(action)) {
            if (cart.containsKey(menuItemId)) {
                CartItem item = cart.get(menuItemId);
                item.setQuantity(item.getQuantity() + quantity);
            } else {
                cart.put(menuItemId, new CartItem(menuItemId, itemName, price, quantity));
            }
        } else if ("remove".equals(action)) {
            cart.remove(menuItemId);
        } else if ("update".equals(action)) {
            if (cart.containsKey(menuItemId)) {
                cart.get(menuItemId).setQuantity(quantity);
            }
        }
        
        session.setAttribute("cart", cart);
        response.sendRedirect(request.getContextPath() + "/viewCart");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        request.getRequestDispatcher("/jsp/cart.jsp").forward(request, response);
    }
    
    public static class CartItem {
        private int menuItemId;
        private String itemName;
        private BigDecimal price;
        private int quantity;
        
        public CartItem(int menuItemId, String itemName, BigDecimal price, int quantity) {
            this.menuItemId = menuItemId;
            this.itemName = itemName;
            this.price = price;
            this.quantity = quantity;
        }
        
        public int getMenuItemId() {
            return menuItemId;
        }
        
        public String getItemName() {
            return itemName;
        }
        
        public BigDecimal getPrice() {
            return price;
        }
        
        public int getQuantity() {
            return quantity;
        }
        
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
        
        public BigDecimal getSubtotal() {
            return price.multiply(new BigDecimal(quantity));
        }
    }
}
