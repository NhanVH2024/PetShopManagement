-- 1.(Customers)
CREATE TABLE customers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    address TEXT
);

-- 2.(Employees: Manager & Sales Staff)
CREATE TABLE employees (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL -- 'MANAGER' or 'SALES_STAFF' we have 2 options
);

-- 3.(Pets - inher. from SaleItem)
CREATE TABLE pets (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price BIGINT NOT NULL,              --Save as VND by large Integer
    species VARCHAR(50) NOT NULL,       -- dog, cat,..
    breed VARCHAR(100),                 -- breed
    age_in_months INT,                  -- Age in months
    is_available BOOLEAN DEFAULT TRUE,  -- True: avalible, False: sold
    photo_path TEXT
);

-- 4.(Products - inher. from SaleItem)
CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    price BIGINT NOT NULL,
    category VARCHAR(50) NOT NULL,      -- Food, Accessories, Toys...
    stock INT NOT NULL DEFAULT 0        -- In stock
);

-- 5. (Orders)
CREATE TABLE orders (
    id SERIAL PRIMARY KEY,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    customer_id INT NOT NULL,
    total_amount BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT fk_order_customer FOREIGN KEY (customer_id) REFERENCES customers(id)
);

-- 6. (Order Lines) in details
CREATE TABLE order_lines (
    id SERIAL PRIMARY KEY,
    order_id INT NOT NULL,
    item_type VARCHAR(20) NOT NULL,     -- 'PET' or 'PRODUCT'
    item_id INT NOT NULL,
    item_name VARCHAR(150) NOT NULL,
    quantity INT NOT NULL,
    unit_price BIGINT NOT NULL,
    subtotal BIGINT NOT NULL,
    CONSTRAINT fk_line_order FOREIGN KEY (order_id) REFERENCES orders(id)
);
