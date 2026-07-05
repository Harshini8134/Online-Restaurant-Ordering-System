<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map"%>
<%@ page import="com.restaurant.servlet.CartServlet.CartItem"%>
<%@ page import="java.math.BigDecimal"%>

<%
    @SuppressWarnings("unchecked")
    Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
    BigDecimal total = BigDecimal.ZERO;
    
    if (cart == null || cart.isEmpty()) {
        cart = new java.util.HashMap<>();
    } else {
        for (CartItem item : cart.values()) {
            total = total.add(item.getSubtotal());
        }
    }
    
    String userName = (String) session.getAttribute("userName");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Shopping Cart</title>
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
        <h1 class="mb-4">Shopping Cart</h1>
        
        <% if (cart.isEmpty()) { %>
            <div class="alert alert-info" role="alert">
                Your cart is empty. <a href="<%= request.getContextPath() %>/home">Continue shopping</a>
            </div>
        <% } else { %>
            <table class="table table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>Item Name</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Subtotal</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (CartItem item : cart.values()) { %>
                        <tr>
                            <td><%= item.getItemName() %></td>
                            <td>$<%= item.getPrice() %></td>
                            <td>
                                <form method="post" action="<%= request.getContextPath() %>/cart" style="display: inline;">
                                    <input type="hidden" name="action" value="update">
                                    <input type="hidden" name="menuItemId" value="<%= item.getMenuItemId() %>">
                                    <input type="hidden" name="itemName" value="<%= item.getItemName() %>">
                                    <input type="hidden" name="price" value="<%= item.getPrice() %>">
                                    <div class="input-group" style="width: 100px;">
                                        <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" class="form-control">
                                        <div class="input-group-append">
                                            <button type="submit" class="btn btn-sm btn-outline-secondary">Update</button>
                                        </div>
                                    </div>
                                </form>
                            </td>
                            <td>$<%= item.getSubtotal() %></td>
                            <td>
                                <form method="post" action="<%= request.getContextPath() %>/cart" style="display: inline;">
                                    <input type="hidden" name="action" value="remove">
                                    <input type="hidden" name="menuItemId" value="<%= item.getMenuItemId() %>">
                                    <input type="hidden" name="itemName" value="<%= item.getItemName() %>">
                                    <input type="hidden" name="price" value="<%= item.getPrice() %>">
                                    <button type="submit" class="btn btn-sm btn-danger">Remove</button>
                                </form>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
            
            <div class="row mt-4">
                <div class="col-md-8"></div>
                <div class="col-md-4">
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">Cart Total</h5>
                            <h3 class="text-success">$<%= total %></h3>
                            <a href="<%= request.getContextPath() %>/checkout" class="btn btn-success btn-block mt-3">Proceed to Checkout</a>
                            <a href="<%= request.getContextPath() %>/home" class="btn btn-secondary btn-block mt-2">Continue Shopping</a>
                        </div>
                    </div>
                </div>
            </div>
        <% } %>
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
