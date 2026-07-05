<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.restaurant.pojo.MenuItem, com.restaurant.pojo.Restaurant"%>

<%
    Restaurant restaurant = (Restaurant) request.getAttribute("restaurant");
    List<MenuItem> menuItems = (List<MenuItem>) request.getAttribute("menuItems");
    List<String> categories = (List<String>) request.getAttribute("categories");
    String userName = (String) session.getAttribute("userName");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= restaurant.getName() %> Menu</title>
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
        <div class="row mb-5">
            <div class="col-md-12">
                <h1><%= restaurant.getName() %></h1>
                <p><strong>Cuisine:</strong> <%= restaurant.getCuisineType() %></p>
                <p><strong>Location:</strong> <%= restaurant.getAddress() %>, <%= restaurant.getCity() %></p>
                <p><strong>Phone:</strong> <%= restaurant.getPhone() %></p>
            </div>
        </div>
        
        <h2 class="mb-4">Menu Items</h2>
        
        <% if (menuItems != null && menuItems.size() > 0) { %>
            <div class="row">
                <% for (MenuItem item : menuItems) { %>
                    <div class="col-md-6 mb-4">
                        <div class="card h-100">
                            <div class="card-body">
                                <h5 class="card-title"><%= item.getItemName() %></h5>
                                <p class="card-text"><%= item.getDescription() %></p>
                                <p><small class="text-muted"><strong>Category:</strong> <%= item.getCategory() %></small></p>
                                <p><strong>Price:</strong> $<%= item.getPrice() %></p>
                                
                                <form method="post" action="<%= request.getContextPath() %>/cart" class="form-inline">
                                    <input type="hidden" name="action" value="add">
                                    <input type="hidden" name="menuItemId" value="<%= item.getMenuItemId() %>">
                                    <input type="hidden" name="itemName" value="<%= item.getItemName() %>">
                                    <input type="hidden" name="price" value="<%= item.getPrice() %>">
                                    <input type="number" name="quantity" value="1" min="1" class="form-control mr-2" style="width: 70px;">
                                    <button type="submit" class="btn btn-success">Add to Cart</button>
                                </form>
                            </div>
                        </div>
                    </div>
                <% } %>
            </div>
        <% } else { %>
            <div class="alert alert-info" role="alert">
                No menu items available at this time.
            </div>
        <% } %>
        
        <div class="mt-5">
            <a href="<%= request.getContextPath() %>/home" class="btn btn-secondary">Back to Restaurants</a>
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
