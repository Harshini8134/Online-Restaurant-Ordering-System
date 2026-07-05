<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Confirmation</title>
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
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card">
                    <div class="card-body text-center">
                        <div style="font-size: 48px; color: #28a745; margin-bottom: 20px;">
                            ✓
                        </div>
                        <h2 class="card-title text-success">Order Placed Successfully!</h2>
                        <p class="card-text text-muted">Thank you for your order. Your order has been confirmed.</p>
                        
                        <div class="alert alert-info mt-4" role="alert">
                            <h4>Order Details</h4>
                            <p><strong>Order ID:</strong> <%= request.getAttribute("orderId") %></p>
                            <p><strong>Total Amount:</strong> $<%= request.getAttribute("totalAmount") %></p>
                        </div>
                        
                        <div class="mt-4">
                            <p>You will receive an email confirmation shortly.</p>
                            <p>You can track your order status in <strong>My Orders</strong> section.</p>
                        </div>
                        
                        <div class="mt-5">
                            <a href="<%= request.getContextPath() %>/orderHistory" class="btn btn-primary btn-lg">View Order History</a>
                            <a href="<%= request.getContextPath() %>/home" class="btn btn-secondary btn-lg">Continue Shopping</a>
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
