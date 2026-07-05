<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.restaurant.pojo.Restaurant"%>

<%
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
    String userName = (String) session.getAttribute("userName");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home - Restaurant Ordering System</title>
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/css/style.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/home">Restaurant Ordering System</a>
            <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ml-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/home">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/viewCart">Cart</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/orderHistory">My Orders</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/logout">Welcome <%= userName %> | Logout</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    
    <div class="container mt-5">
        <h1 class="mb-5">Browse Restaurants</h1>
        
        <div class="row mb-4">
            <div class="col-md-12">
                <form method="get" action="home" class="form-inline">
                    <input type="text" class="form-control mr-2" placeholder="Search by city" name="city">
                    <input type="text" class="form-control mr-2" placeholder="Search by cuisine" name="cuisine">
                    <button type="submit" class="btn btn-primary">Search</button>
                </form>
            </div>
        </div>
        
        <% if (restaurants != null && restaurants.size() > 0) { %>
            <div class="row">
                <% for (Restaurant restaurant : restaurants) { %>
                    <div class="col-md-4 mb-4">
                        <div class="card h-100 shadow-sm">
                            <img class="card-img-top" src="<%= restaurant.getImageUrl() != null ? restaurant.getImageUrl() : "https://via.placeholder.com/300x200" %>" alt="<%= restaurant.getName() %>">
                            <div class="card-body">
                                <h5 class="card-title"><%= restaurant.getName() %></h5>
                                <p class="card-text"><%= restaurant.getDescription() %></p>
                                <p><small class="text-muted"><strong>Cuisine:</strong> <%= restaurant.getCuisineType() %></small></p>
                                <p><small class="text-muted"><strong>Location:</strong> <%= restaurant.getCity() %>, <%= restaurant.getState() %></small></p>
                                <p><small class="text-muted"><strong>Phone:</strong> <%= restaurant.getPhone() %></small></p>
                            </div>
                            <div class="card-footer bg-white">
                                <a href="<%= request.getContextPath() %>/menu?restaurantId=<%= restaurant.getRestaurantId() %>" class="btn btn-primary btn-block">View Menu</a>
                            </div>
                        </div>
                    </div>
                <% } %>
            </div>
        <% } else { %>
            <div class="alert alert-info" role="alert">
                No restaurants found. Please try a different search.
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
