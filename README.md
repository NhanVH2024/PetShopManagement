[user_guideline_readme.txt](https://github.com/user-attachments/files/35590262/user_guideline_readme.txt)
================================================================================
                PAWS & CO - PET SHOP MANAGEMENT SYSTEM
                   USER GUIDELINE & SETUP MANUAL
================================================================================

1. PROJECT OVERVIEW
--------------------------------------------------------------------------------
PAWS & CO is a desktop-based Pet Shop Management System developed in Java using
Object-Oriented Programming (OOP) principles, JavaFX for the Graphical User 
Interface (GUI), and PostgreSQL (via Pure JDBC) for persistent data storage.

The system supports end-to-end store operations including Point-of-Sale (POS)
checkout, pet & retail product inventory management, customer registration,
role-based access control, and daily revenue reporting.

[HIGHLIGHT - CẦN ĐIỀN: Bổ sung thông tin nhóm/môn học nếu giảng viên yêu cầu]
- Course / Subject : Object-Oriented Programming (OOP)
- Repository URL   : https://github.com/NhanVH2024/PetShopManagement
- Team Members     : 1.	Trương Minh Khang – 104240725
                     2.	Tạ Ngọc Lan – 104240157
                     3.	Võ Hiếu Nhân– 104240013



2. SYSTEM REQUIREMENTS & TOOLS USED
--------------------------------------------------------------------------------
To build and run this project, please ensure the following tools and libraries
are installed on your machine:

- Programming Language : Java Development Kit (JDK) 21 or higher
- Build & Dependency   : Apache Maven (configured via pom.xml)
- GUI Framework        : JavaFX 21.0.5 (org.openjfx:javafx-controls)
- Database Server      : PostgreSQL 15+ (with pgAdmin 4 or psql CLI)
- JDBC Driver          : PostgreSQL JDBC Driver 42.7.2 (org.postgresql:postgresql)
- Recommended IDE      : Apache NetBeans IDE (v21 - v31) or IntelliJ IDEA
- Version Control      : Git & GitHub


3. SERVER, DATABASE & NETWORK CONFIGURATION
--------------------------------------------------------------------------------
The application connects to a local PostgreSQL database server using Pure JDBC.

- Server Host / IP     : localhost (127.0.0.1)
- Server Port          : 5432 (Default PostgreSQL port)
- Database Name        : petshop_db
- JDBC Connection URL  : jdbc:postgresql://localhost:5432/petshop_db
- Database Username    : postgres
- Database Password    : [HIGHLIGHT - CẦN ĐIỀN: Nhập mật khẩu PostgreSQL cục bộ 
                         của máy bạn vào file DBConnection.java, dòng 11]

* Note: If deploying PostgreSQL on a separate LAN machine, update the IP address
  and port in: src/main/java/com/petshop/repository/DBConnection.java


4. INSTALLATION & DATABASE SETUP GUIDE
--------------------------------------------------------------------------------
Step 1: Clone or Download the Source Code
   git clone https://github.com/NhanVH2024/PetShopManagement.git

Step 2: Create the Database in PostgreSQL
   1. Open pgAdmin 4 (or PostgreSQL terminal).
   2. Create a new database named: petshop_db

Step 3: Initialize Tables & Seed Sample Data
   1. Open the Query Tool for 'petshop_db'.
   2. Open and execute the script "Table Initialize.sql" (located in the root
      project folder) to create the 6 relational tables:
      (customers, employees, pets, products, orders, order_lines).
   3. Open and execute the script "Petshop sample test.sql" to insert default
      user accounts, sample pets, products, customers, and historical orders.

Step 4: Configure Database Credentials in Java
   1. Open the project in Apache NetBeans IDE.
   2. Navigate to: Source Packages -> com.petshop.repository -> DBConnection.java
   3. Update the PASSWORD constant (Line 11) to match your local PostgreSQL
      password, then press Ctrl + S to save.

Step 5: Build and Run the Application
   - Method A (Recommended via Maven Plugin):
     Open Terminal in the project root directory and run:
     mvn clean javafx:run
   - Method B (Via NetBeans IDE):
     Right-click the project -> Build with Dependencies -> Right-click file
     "com.petshop.view.code_ui_o_day_nha.java" -> Run File.


5. USER ACCOUNTS & ROLE PERMISSIONS
--------------------------------------------------------------------------------
After running "Petshop sample test.sql", use the following pre-configured
accounts to log in and test role-based features:

[Account 1: Store Manager - Full Administrative Privileges]
- Username : manager1
- Password : pass123
- Role     : MANAGER
- Permissions:
  + Full access to POS Checkout (create orders, register new customers).
  + Full CRUD access to Pets & Products (Add, Edit, Delete items).
  + Full access to the Revenue Report tab and daily sales bar charts.

[Account 2: Sales Staff - Front-Desk Operational Privileges]
- Username : staff1
- Password : pass123
- Role     : SALES_STAFF
- Permissions:
  + Access to POS Checkout (add available pets/products to cart, checkout).
  + Access to Customers tab (view, search, and register new customers).
  + Read-only access to Pets & Products lists (cannot Add, Edit, or Delete).
  + Restricted from viewing the Revenue Report tab.


6. STEP-BY-STEP USER OPERATION MANUAL
--------------------------------------------------------------------------------
6.1. Login & Welcome Screen
   - Launch the application. Enter a valid Username and Password, then click
     "Sign in to Store".
   - Click "SHOP NOW ->" on the welcome banner to enter the main workspace.

6.2. Creating a New Order (POS Checkout)
   - Select "New Order" from the left sidebar.
   - Choose between "Available Pets" and "Pet Supplies" tabs.
   - Select an item (specify quantity for products) and click "Add to Cart".
     * System automatically prevents selling unavailable pets or exceeding
       available product stock.
   - On the right panel, select an existing customer from the dropdown (or click
     "+ New" to register a walk-in customer).
   - Click "Complete Checkout" and confirm. Inventory stock and pet availability
     status are updated automatically in PostgreSQL.

6.3. Managing Pets & Products (Manager Only)
   - Navigate to "Pets" or "Products" on the left sidebar.
   - Use the search bar or "Available only" checkbox to filter records.
   - Products with stock <= 5 are highlighted with a red "Low" badge.
   - Click "+ Add Pet" / "+ Add Product" to create new entries (pet photos are
     automatically copied to the local "pet_images/" directory).
   - Select a row and click "Edit" to modify details/restock, or "Delete" to
     permanently remove the record.

6.4. Viewing Revenue Reports (Manager Only)
   - Navigate to "Revenue" on the left sidebar.
   - Pick a "From" date and "To" date, then click "Show Report".
   - View total revenue, active sales days, and the daily revenue bar chart.

6.5. Logging Out
   - Click "Log out" at the bottom of the left sidebar to end the current
     session and return to the Login screen.


7. TROUBLESHOOTING
--------------------------------------------------------------------------------
- Error: "System error: cannot reach the database."
  -> Verify that the PostgreSQL service is running on port 5432, database
     'petshop_db' exists, and PASSWORD in DBConnection.java is correct.
- Error: "JavaFX runtime components are missing"
  -> Run the application using Maven ("mvn javafx:run") instead of running
     a plain Java main class without module-path arguments.
================================================================================
