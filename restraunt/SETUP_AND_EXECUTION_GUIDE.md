# Restaurant Ordering System - Setup & Execution Guide

## Project Overview
This is a Java Full Stack Web Application built with:
- **Backend**: Core Java, Servlets, JDBC
- **Database**: MySQL with DAO Design Pattern
- **Frontend**: JSP, HTML5, CSS3, Bootstrap 4
- **Server**: Apache Tomcat
- **Architecture**: DAO Pattern with 5 Database Tables, 5 POJO Classes

---

## Prerequisites

Before you begin, ensure you have the following installed:

1. **Java Development Kit (JDK)** - Version 8 or higher
   - Download from: https://www.oracle.com/java/technologies/javase-downloads.html
   - Set JAVA_HOME environment variable

2. **Apache Tomcat** - Version 9.0 or higher
   - Download from: https://tomcat.apache.org/download-90.cgi
   - Extract to a folder (e.g., C:\apache-tomcat-9.0.x)

3. **MySQL Server** - Version 5.7 or higher
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Install and start MySQL service

4. **MySQL JDBC Driver** - mysql-connector-java-8.x.x.jar
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Place in: e:\restraunt\lib\

---

## Step 1: Database Setup

### 1.1 Start MySQL
```powershell
# Windows - MySQL should be running as a service
# Verify by opening Command Prompt:
mysql --version

# Or start MySQL service:
net start MySQL80
```

### 1.2 Create Database and Tables
```powershell
# Open MySQL Command Line Client or use terminal:
mysql -u root -p

# Enter your MySQL root password
```

### 1.3 Execute SQL Schema
```sql
-- Copy and paste all commands from: e:\restraunt\sql\database_schema.sql

CREATE DATABASE IF NOT EXISTS restaurant_db;
USE restaurant_db;

# [Execute all CREATE TABLE statements from the database_schema.sql file]
```

### 1.4 Insert Sample Data (Optional)
```sql
-- Insert test restaurants
INSERT INTO restaurants (name, cuisine_type, email, phone, address, city, state, zipcode, country, is_active) 
VALUES 
('Pizza Paradise', 'Italian', 'pizza@restaurant.com', '555-0001', '123 Main St', 'New York', 'NY', '10001', 'USA', TRUE),
('Dragon Wok', 'Chinese', 'dragon@restaurant.com', '555-0002', '456 Oak Ave', 'New York', 'NY', '10002', 'USA', TRUE),
('Taj Mahal', 'Indian', 'taj@restaurant.com', '555-0003', '789 Pine Rd', 'New York', 'NY', '10003', 'USA', TRUE);

-- Insert test user
INSERT INTO users (email, password, first_name, last_name, phone, address, city, state, zipcode, country) 
VALUES ('test@example.com', 'password123', 'John', 'Doe', '555-1234', '100 Test St', 'New York', 'NY', '10001', 'USA');
```

---

## Step 2: Project Configuration

### 2.1 Update Database Connection
Edit: `e:\restraunt\src\main\java\com\restaurant\dao\DBConnection.java`

```java
// Modify these credentials to match your MySQL setup:
private static final String DB_URL = "jdbc:mysql://localhost:3306/restaurant_db";
private static final String DB_USER = "root";          // Your MySQL username
private static final String DB_PASSWORD = "password";   // Your MySQL password
```

### 2.2 Create Folder Structure
```
e:\restraunt\
├── src\
│   └── main\java\com\restaurant\  [Already created]
├── WebContent\
│   ├── jsp\                        [Already created]
│   ├── css\                        [Already created]
│   └── WEB-INF\
│       ├── web.xml                 [Already created]
│       └── lib\                    [Create this folder]
├── build\                          [Will be created after compilation]
└── sql\
    └── database_schema.sql         [Already created]
```

### 2.3 Add MySQL JDBC Driver
- Download mysql-connector-java-8.0.33.jar
- Place it in: `e:\restraunt\WebContent\WEB-INF\lib\`

---

## Step 3: Compilation

### 3.1 Using Command Line (Windows PowerShell)

```powershell
# Navigate to project directory
cd e:\restraunt

# Compile Java files
javac -d build\classes -cp "WebContent\WEB-INF\lib\*" ^
  src\main\java\com\restaurant\pojo\*.java ^
  src\main\java\com\restaurant\dao\*.java ^
  src\main\java\com\restaurant\servlet\*.java
```

### 3.2 Or Using IDE (Eclipse/IntelliJ)

**Eclipse:**
1. Create new Dynamic Web Project
2. Copy source files to src folder
3. Set Build Path → Add External JARs (mysql-connector)
4. Project → Clean → Build All

**IntelliJ:**
1. Create new Java Web Application project
2. Copy source files
3. Add JAR to Libraries
4. Build → Build Project

---

## Step 4: Build WAR File

### 4.1 Create Deployment Package

```powershell
# Create WAR file structure
mkdir e:\restraunt\dist
cd e:\restraunt

# Copy compiled classes
Copy-Item -Recurse build\classes\* -Destination dist\WEB-INF\classes\

# Copy web resources
Copy-Item -Recurse WebContent\* -Destination dist\

# Copy libraries
Copy-Item -Recurse WebContent\WEB-INF\lib\* -Destination dist\WEB-INF\lib\
```

### 4.2 Create WAR File (Using jar command)

```powershell
cd e:\restraunt\dist

# Create WAR file
jar -cf restaurant.war *
```

---

## Step 5: Deploy to Apache Tomcat

### 5.1 Copy WAR to Tomcat

```powershell
# Copy the WAR file to Tomcat webapps
Copy-Item e:\restraunt\dist\restaurant.war -Destination "C:\apache-tomcat-9.0.x\webapps\"

# Or rename it to ROOT.war to make it the default application
Copy-Item e:\restraunt\dist\restaurant.war -Destination "C:\apache-tomcat-9.0.x\webapps\ROOT.war"
```

### 5.2 Start Tomcat

**Windows:**
```powershell
# Navigate to Tomcat bin directory
cd C:\apache-tomcat-9.0.x\bin

# Start Tomcat
.\startup.bat

# Or in PowerShell:
.\startup.ps1

# To stop:
.\shutdown.bat
```

**Verify Tomcat is running:**
- Open browser and go to: http://localhost:8080
- You should see Tomcat home page

---

## Step 6: Access the Application

### 6.1 Open Application
```
URL: http://localhost:8080/restaurant
   or
URL: http://localhost:8080/ (if deployed as ROOT)
```

### 6.2 Test Credentials

**Login Page:**
- URL: http://localhost:8080/restaurant/login

**Test Account (if sample data inserted):**
- Email: `test@example.com`
- Password: `password123`

**Or Register New Account:**
- Click "Register here" link
- Fill in registration form
- Login with credentials

---

## Project Workflow / User Flow

1. **User Registration/Login**
   - Access: /register or /login
   - Sessions managed for authenticated users

2. **Browse Restaurants**
   - Access: /home
   - Search by city or cuisine
   - View restaurant details

3. **View Menu**
   - Click "View Menu" on restaurant card
   - Browse available menu items by category

4. **Add to Cart**
   - Select quantity and click "Add to Cart"
   - Items stored in session

5. **View Cart**
   - Access: /cart (or /viewCart)
   - Update quantities or remove items
   - See total amount

6. **Checkout**
   - Fill delivery address
   - Add special instructions
   - Select payment method
   - Place order

7. **Order Confirmation**
   - See order ID and total
   - Redirected to confirmation page

8. **Order History**
   - Access: /orderHistory
   - View all past orders
   - Click order to see details

---

## Database Tables Reference

| Table | Purpose | Key Fields |
|-------|---------|-----------|
| users | Customer accounts | user_id, email, password, address |
| restaurants | Restaurant details | restaurant_id, name, cuisine_type, city |
| menu_items | Food items | menu_item_id, restaurant_id, price, category |
| orders | Customer orders | order_id, user_id, restaurant_id, total_amount, status |
| order_items | Items in order | order_item_id, order_id, menu_item_id, quantity |

---

## Servlet Mappings

| Servlet | URL | Purpose |
|---------|-----|---------|
| LoginServlet | /login | User authentication |
| RegisterServlet | /register | New user registration |
| HomeServlet | /home | Browse restaurants |
| RestaurantMenuServlet | /menu | View menu items |
| CartServlet | /cart | Manage shopping cart |
| CheckoutServlet | /checkout | Process order |
| OrderHistoryServlet | /orderHistory | View past orders |
| LogoutServlet | /logout | Logout user |

---

## Troubleshooting

### Issue: "Connection refused" or Database not found
```
Solution:
1. Verify MySQL service is running: net start MySQL80
2. Check DB_URL, username, password in DBConnection.java
3. Ensure restaurant_db database exists
```

### Issue: WAR fails to deploy
```
Solution:
1. Check Tomcat logs: C:\apache-tomcat-9.0.x\logs\catalina.out
2. Verify web.xml is valid XML
3. Ensure all required JARs are in WEB-INF\lib\
```

### Issue: "Class not found: com.mysql.cj.jdbc.Driver"
```
Solution:
1. Download mysql-connector-java-8.0.33.jar
2. Place in: WebContent\WEB-INF\lib\
3. Recompile and redeploy
```

### Issue: Session attributes not persisting
```
Solution:
1. Check browser cookies are enabled
2. Verify session-config in web.xml
3. Check Tomcat SESSION persistence settings
```

---

## Performance Optimization Tips

1. **Connection Pooling** - Consider implementing HikariCP
2. **Caching** - Add Redis for session and restaurant data
3. **Database Indexing** - Already included in schema
4. **Query Optimization** - Use prepared statements (already implemented)

---

## Security Considerations

1. **Password Hashing** - Currently stores plain text (implement BCrypt)
2. **SQL Injection** - Protected via PreparedStatements ✓
3. **Session Management** - HttpOnly cookies configured ✓
4. **Input Validation** - Add validation layer
5. **HTTPS** - Configure SSL/TLS in Tomcat

---

## Next Steps (Enhancements)

- [ ] Implement payment gateway integration
- [ ] Add email notifications
- [ ] Implement password reset functionality
- [ ] Add restaurant admin panel
- [ ] Implement ratings and reviews
- [ ] Add order tracking real-time updates
- [ ] Implement push notifications
- [ ] Add REST API endpoints

---

**Project Created**: July 5, 2026
**Version**: 1.0
**Status**: Ready for Deployment
