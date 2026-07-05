<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map"%>
<%@ page import="com.restaurant.servlet.CartServlet.CartItem"%>
<%@ page import="java.math.BigDecimal"%>

<%
    @SuppressWarnings("unchecked")
    Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
    BigDecimal total = BigDecimal.ZERO;
    int restaurantId = 1; // This should come from the cart context
    
    if (cart == null || cart.isEmpty()) {
        response.sendRedirect(request.getContextPath() + "/viewCart");
        return;
    } else {
        for (CartItem item : cart.values()) {
            total = total.add(item.getSubtotal());
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout</title>
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/css/style.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/home">Restaurant Ordering System</a>
        </div>
    </nav>
    
    <div class="container mt-5">
        <h1 class="mb-4">Checkout</h1>
        
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-danger" role="alert">
                <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>
        
        <div class="row">
            <div class="col-md-8">
                <form method="post" action="checkout">
                    <div class="card mb-4">
                        <div class="card-header bg-primary text-white">
                            <h5>Delivery Details</h5>
                        </div>
                        <div class="card-body">
                            <div class="form-group">
                                <label for="deliveryAddress">Delivery Address</label>
                                <textarea class="form-control" id="deliveryAddress" name="deliveryAddress" rows="3" required></textarea>
                            </div>
                            <div class="form-group">
                                <label for="specialInstructions">Special Instructions (Optional)</label>
                                <textarea class="form-control" id="specialInstructions" name="specialInstructions" rows="2"></textarea>
                            </div>
                        </div>
                    </div>
                    
                    <div class="card mb-4">
                        <div class="card-header bg-primary text-white">
                            <h5>Payment Method</h5>
                        </div>
                        <div class="card-body">
                            <div class="form-check">
                                <input class="form-check-input" type="radio" name="paymentMethod" id="cod" value="Cash on Delivery" required>
                                <label class="form-check-label" for="cod">
                                    Cash on Delivery
                                </label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="radio" name="paymentMethod" id="card" value="Credit/Debit Card">
                                <label class="form-check-label" for="card">
                                    Credit/Debit Card
                                </label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="radio" name="paymentMethod" id="wallet" value="Digital Wallet">
                                <label class="form-check-label" for="wallet">
                                    Digital Wallet
                                </label>
                            </div>
                        </div>
                    </div>
                    
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button type="submit" class="btn btn-success btn-lg">Place Order</button>
                    <a href="<%= request.getContextPath() %>/viewCart" class="btn btn-secondary btn-lg">Back to Cart</a>
                </form>
            </div>
            
            <div class="col-md-4">
                <div class="card">
                    <div class="card-header bg-dark text-white">
                        <h5>Order Summary</h5>
                    </div>
                    <div class="card-body">
                        <% for (CartItem item : cart.values()) { %>
                            <div class="d-flex justify-content-between mb-2">
                                <span><%= item.getItemName() %> (x<%= item.getQuantity() %>)</span>
                                <span>$<%= item.getSubtotal() %></span>
                            </div>
                        <% } %>
                        <hr>
                        <div class="d-flex justify-content-between">
                            <h5>Total</h5>
                            <h4 class="text-success">$<%= total %></h4>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <footer class="bg-dark text-white mt-5 py-4">
        <div class="container text-center">
            <p>&copy; 2024 Restaurant Ordering System. All rights reserved.</p>
        </div>
    </footer>
    
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
