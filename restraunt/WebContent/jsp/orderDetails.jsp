<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.restaurant.pojo.Order, com.restaurant.pojo.OrderItem"%>

<%
    Order order = (Order) request.getAttribute("order");
    List<OrderItem> orderItems = (List<OrderItem>) request.getAttribute("orderItems");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Details</title>
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/css/style.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/home">Restaurant Ordering System</a>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ml-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/home">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/viewCart">Cart</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/logout">Logout</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    
    <div class="container mt-5">
        <h1 class="mb-4">Order Details</h1>
        
        <div class="row">
            <div class="col-md-8">
                <div class="card mb-4">
                    <div class="card-header bg-primary text-white">
                        <h5>Order #<%= order.getOrderId() %></h5>
                    </div>
                    <div class="card-body">
                        <p><strong>Order Date:</strong> <%= order.getOrderDate() %></p>
                        <p><strong>Status:</strong> <span class="badge badge-info"><%= order.getOrderStatus().getValue() %></span></p>
                        <p><strong>Delivery Address:</strong></p>
                        <p><%= order.getDeliveryAddress() %></p>
                        <% if (order.getSpecialisedInstructions() != null && !order.getSpecialisedInstructions().isEmpty()) { %>
                            <p><strong>Special Instructions:</strong></p>
                            <p><%= order.getSpecialisedInstructions() %></p>
                        <% } %>
                    </div>
                </div>
                
                <div class="card">
                    <div class="card-header bg-primary text-white">
                        <h5>Order Items</h5>
                    </div>
                    <div class="card-body">
                        <% if (orderItems != null && orderItems.size() > 0) { %>
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>Item ID</th>
                                        <th>Quantity</th>
                                        <th>Price</th>
                                        <th>Subtotal</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <% for (OrderItem item : orderItems) { %>
                                        <tr>
                                            <td>#<%= item.getMenuItemId() %></td>
                                            <td><%= item.getQuantity() %></td>
                                            <td>$<%= item.getPrice() %></td>
                                            <td>$<%= item.getSubtotal() %></td>
                                        </tr>
                                    <% } %>
                                </tbody>
                            </table>
                        <% } %>
                    </div>
                </div>
            </div>
            
            <div class="col-md-4">
                <div class="card">
                    <div class="card-header bg-dark text-white">
                        <h5>Order Total</h5>
                    </div>
                    <div class="card-body">
                        <p><strong>Subtotal:</strong> $<%= order.getTotalAmount() %></p>
                        <hr>
                        <h4 class="text-success">Total: $<%= order.getTotalAmount() %></h4>
                        <p class="text-muted mt-3"><strong>Payment Method:</strong> <%= order.getPaymentMethod() %></p>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="mt-4">
            <a href="<%= request.getContextPath() %>/orderHistory" class="btn btn-secondary">Back to Order History</a>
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
