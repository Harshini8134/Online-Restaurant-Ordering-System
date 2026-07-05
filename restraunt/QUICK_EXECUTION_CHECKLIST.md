# QUICK EXECUTION CHECKLIST

## Pre-Execution (One-Time Setup)

### ✓ Prerequisites
- [ ] JDK 8+ installed and JAVA_HOME set
- [ ] Apache Tomcat 9.0+ downloaded and extracted
- [ ] MySQL Server installed and running
- [ ] MySQL JDBC Driver (mysql-connector-java-8.0.33.jar) in hand

### ✓ Database Setup
- [ ] Create database: `CREATE DATABASE restaurant_db;`
- [ ] Execute SQL schema from: `e:\restraunt\sql\database_schema.sql`
- [ ] Insert sample data (optional)

### ✓ Configuration
- [ ] Update DB credentials in: `e:\restraunt\src\main\java\com\restaurant\dao\DBConnection.java`
  ```
  DB_URL = "jdbc:mysql://localhost:3306/restaurant_db"
  DB_USER = "root"
  DB_PASSWORD = "your_password"
  ```

### ✓ Project Setup
- [ ] Create folder: `e:\restraunt\WebContent\WEB-INF\lib\`
- [ ] Copy mysql-connector-java-8.0.33.jar to lib folder
- [ ] Create folder: `e:\restraunt\build\classes\`

---

## Compilation Steps (Every Time You Modify Code)

### Step 1: Compile Java Source Files
```powershell
cd e:\restraunt

# Create build directory structure
mkdir -Force build\classes

# Compile all Java files
javac -d build\classes -cp "WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar" ^
  src\main\java\com\restaurant\pojo\*.java ^
  src\main\java\com\restaurant\dao\*.java ^
  src\main\java\com\restaurant\servlet\*.java
```

### Step 2: Create WAR Distribution
```powershell
# Create dist folder
mkdir -Force dist

# Copy compiled classes
Copy-Item -Recurse -Force build\classes\* -Destination dist\WEB-INF\classes\

# Copy JSP and resources
Copy-Item -Recurse -Force WebContent\jsp -Destination dist\
Copy-Item -Recurse -Force WebContent\css -Destination dist\
Copy-Item WebContent\WEB-INF\web.xml -Destination dist\WEB-INF\

# Copy libraries
Copy-Item -Force WebContent\WEB-INF\lib\*.jar -Destination dist\WEB-INF\lib\

# Create META-INF directory
mkdir -Force dist\META-INF
```

### Step 3: Create WAR File
```powershell
cd e:\restraunt\dist

# Generate WAR file
jar -cf ..\restaurant.war *

cd ..
# WAR created: e:\restraunt\restaurant.war
```

---

## Deployment Steps (Every Application Start)

### Step 1: Prepare Tomcat
```powershell
# Navigate to Tomcat
cd C:\apache-tomcat-9.0.x\webapps

# Remove old deployment (if exists)
Remove-Item -Recurse -Force restaurant
Remove-Item -Force restaurant.war

# Copy new WAR
Copy-Item e:\restraunt\restaurant.war -Destination .
```

### Step 2: Start Tomcat
```powershell
cd C:\apache-tomcat-9.0.x\bin

# Start Tomcat Server
.\startup.bat

# Wait for message: "Server startup in X ms"
```

### Step 3: Verify Deployment
```powershell
# Check Tomcat logs
Get-Content ..\logs\catalina.out -Tail 20

# Expected: "Restaurant Ordering System loaded successfully"
```

---

## Access Application

```
URL: http://localhost:8080/restaurant/login
```

### Test Login
```
Email: test@example.com
Password: password123
```

### Or Register New Account
```
Click: "Register here"
Fill form and submit
```

---

## Common Commands Reference

### Start MySQL
```powershell
net start MySQL80
```

### Stop MySQL
```powershell
net stop MySQL80
```

### Connect to MySQL
```powershell
mysql -u root -p
# Enter password when prompted
```

### Start Tomcat
```powershell
cd C:\apache-tomcat-9.0.x\bin
.\startup.bat
```

### Stop Tomcat
```powershell
cd C:\apache-tomcat-9.0.x\bin
.\shutdown.bat
```

### View Tomcat Logs
```powershell
cd C:\apache-tomcat-9.0.x\logs
Get-Content catalina.out -Tail 50
```

---

## Module Breakdown

### What We Have
✓ 5 POJO Classes:
  - User
  - Restaurant
  - MenuItem
  - Order
  - OrderItem

✓ 5 DAO Interfaces:
  - UserDAO
  - RestaurantDAO
  - MenuItemDAO
  - OrderDAO
  - OrderItemDAO

✓ 5 DAO Implementations:
  - UserDAOImpl
  - RestaurantDAOImpl
  - MenuItemDAOImpl
  - OrderDAOImpl
  - OrderItemDAOImpl

✓ 8 Servlet Controllers:
  - LoginServlet
  - RegisterServlet
  - HomeServlet (Browse Restaurants)
  - RestaurantMenuServlet (View Menu)
  - CartServlet (Shopping Cart Logic)
  - CheckoutServlet (Place Order)
  - OrderHistoryServlet (View Orders)
  - LogoutServlet

✓ 10 JSP Pages:
  - login.jsp
  - register.jsp
  - home.jsp
  - menu.jsp
  - cart.jsp
  - checkout.jsp
  - orderConfirmation.jsp
  - orderHistory.jsp
  - orderDetails.jsp
  - error.jsp

✓ 1 CSS File:
  - style.css (Bootstrap 4 + Custom Styling)

✓ 1 Configuration:
  - web.xml (Servlet & URL mappings)

✓ 1 Database:
  - database_schema.sql (5 tables with relationships)

✓ 1 Connection Manager:
  - DBConnection.java (JDBC Connection Pool)

---

## Expected Application Flow

1. User navigates to: http://localhost:8080/restaurant/login
2. User registers or logs in
3. User redirected to /home (Browse Restaurants)
4. User clicks restaurant → /menu (View Menu Items)
5. User adds items to cart (Session stored)
6. User clicks "View Cart" → /cart
7. User proceeds to checkout → /checkout
8. User fills delivery details and payment method
9. Order created in database
10. User redirected to /orderConfirmation
11. User can view order history at /orderHistory

---

## Key Features Implemented

✓ User Authentication & Session Management
✓ Restaurant Browsing with Filtering
✓ Menu Viewing with Categories
✓ Shopping Cart (Session-based)
✓ Order Placement with Details
✓ Order History & Status Tracking
✓ CRUD Operations on all entities
✓ Input Validation
✓ Error Handling
✓ Responsive UI with Bootstrap 4

---

## Troubleshooting Quick Links

- Database Connection Issue → Check DBConnection.java
- WAR Deployment Issue → Check Tomcat logs
- JDBC Driver Issue → Check mysql-connector JAR in lib/
- JSP Not Loading → Check web.xml servlet mappings
- Session Lost → Check browser cookies and session config

---

## Files & Locations Summary

```
e:\restraunt\
├── src\main\java\com\restaurant\
│   ├── pojo\ → 5 POJO classes
│   ├── dao\  → DAO interfaces + implementations
│   └── servlet\ → 8 Servlets
├── WebContent\
│   ├── jsp\ → 10 JSP pages
│   ├── css\ → style.css
│   └── WEB-INF\
│       ├── web.xml → Configuration
│       └── lib\ → mysql-connector-java.jar
├── sql\
│   └── database_schema.sql
├── build\
│   └── classes\ → Compiled .class files
├── dist\ → WAR distribution folder
└── restaurant.war → Deployable package
```

---

## Success Indicators

✓ Application starts without errors
✓ Login page loads at http://localhost:8080/restaurant/login
✓ Can register new user  
✓ Can login with credentials
✓ Can browse restaurants
✓ Can view menu items
✓ Can add items to cart
✓ Can place order
✓ Order appears in order history

---

**Status**: ✓ PROJECT COMPLETE AND READY FOR EXECUTION
**Total Components**: 30+ files
**Database Tables**: 5 with relationships
**Servlets**: 8
**JSP Pages**: 10
**Ready for**: Production or Learning
