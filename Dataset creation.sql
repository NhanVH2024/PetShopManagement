-- =========================================================================
-- PET SHOP MANAGEMENT SYSTEM - EXTENDED VIETNAMESE & INTERNATIONAL SEEDING
-- =========================================================================

-- 1. Clean old data and reset auto-increment IDs back to 1
TRUNCATE TABLE order_lines, orders, pets, products, customers, employees RESTART IDENTITY CASCADE;

-- 2. Seed Employees (3 Managers, 5 Sales Staff - Vietnamese & International names)
INSERT INTO employees (name, phone, email, address, username, password, role) VALUES 
('Alice Smith', '0901234567', 'alice.manager@petshop.com', 'Thu Dau Mot, Binh Duong', 'manager1', 'pass123', 'MANAGER'),
('Nguyen Minh Tuan', '0902345678', 'tuan.nguyen@petshop.com', 'Ben Cat, Binh Duong', 'manager2', 'pass123', 'MANAGER'),
('Tran Thi Mai Anh', '0903456789', 'anh.tran@petshop.com', 'District 1, Ho Chi Minh City', 'manager3', 'pass123', 'MANAGER'),
('Bob Johnson', '0907654321', 'bob.staff@petshop.com', 'Tan Hiep, Ho Chi Minh City', 'staff1', 'pass123', 'SALES_STAFF'),
('Le Hoang Nam', '0908765432', 'nam.le@petshop.com', 'Thu Duc City, Ho Chi Minh City', 'staff2', 'pass123', 'SALES_STAFF'),
('Pham Ngoc Han', '0909876543', 'han.pham@petshop.com', 'Di An, Binh Duong', 'staff3', 'pass123', 'SALES_STAFF'),
('Vo Quoc Bao', '0912345670', 'bao.vo@petshop.com', 'Binh Thanh District, HCMC', 'staff4', 'pass123', 'SALES_STAFF'),
('Do Thuy Linh', '0913456780', 'linh.do@petshop.com', 'Go Vap District, HCMC', 'staff5', 'pass123', 'SALES_STAFF');

-- 3. Seed Customers (15 diverse Vietnamese & International customer profiles)
INSERT INTO customers (name, phone, email, address) VALUES 
('Nguyen Van An', '0911223344', 'an.nguyen@gmail.com', 'Ben Cat, Binh Duong'),
('Tran Thi Bich Ngoc', '0988776655', 'ngoc.tran@gmail.com', 'Thu Dau Mot, Binh Duong'),
('Le Minh Khoa', '0933445566', 'khoa.le@gmail.com', 'District 1, Ho Chi Minh City'),
('Pham Thu Thao', '0944556677', 'thao.pham@yahoo.com', 'District 7, Ho Chi Minh City'),
('Hoang Gia Huy', '0955667788', 'huy.hoang@outlook.com', 'Thu Duc City, Ho Chi Minh City'),
('Dang Hoang Yen', '0966778899', 'yen.dang@gmail.com', 'Binh Thanh District, HCMC'),
('Bui Duc Thang', '0977889900', 'thang.bui@gmail.com', 'Tan Binh District, HCMC'),
('Ngo Thanh Truc', '0922334455', 'truc.ngo@gmail.com', 'Tan Hiep, Ho Chi Minh City'),
('Vu Dinh Phong', '0931122334', 'phong.vu@gmail.com', 'Bien Hoa, Dong Nai'),
('Doan Kim Ngan', '0942233445', 'ngan.doan@gmail.com', 'District 3, Ho Chi Minh City'),
('Trinh Quoc Trung', '0953344556', 'trung.trinh@gmail.com', 'Phu Nhuan District, HCMC'),
('Ly Hai Yen', '0964455667', 'haiyen.ly@gmail.com', 'Di An, Binh Duong'),
('John Doe', '0975566778', 'john.doe@gmail.com', 'District 2, Ho Chi Minh City'),
('Jane Mary', '0986677889', 'jane.mary@gmail.com', 'District 1, Ho Chi Minh City'),
('Truong Tan Phat', '0997788990', 'phat.truong@gmail.com', 'Thu Dau Mot, Binh Duong');

-- 4. Seed Pets (22 pets across Dogs, Cats, Rabbits, Birds, Hamsters; 18 available, 4 sold)
INSERT INTO pets (name, price, species, breed, age_in_months, is_available, photo_path) VALUES 
('Milo', 3500000, 'Dog', 'Toy Poodle', 3, true, '/images/poodle.png'),
('Luna', 5000000, 'Cat', 'British Shorthair', 4, true, '/images/bsh.png'),
('Max', 6500000, 'Dog', 'Pembroke Welsh Corgi', 3, true, '/images/corgi.png'),
('Bella', 2800000, 'Cat', 'Persian', 5, false, '/images/persian.png'),
('Charlie', 8000000, 'Dog', 'Golden Retriever', 2, true, '/images/golden.png'),
('Lucy', 4200000, 'Cat', 'Scottish Fold', 4, true, '/images/scottish.png'),
('Cooper', 9500000, 'Dog', 'Alaskan Malamute', 3, true, '/images/alaskan.png'),
('Daisy', 1500000, 'Rabbit', 'Holland Lop', 2, true, '/images/rabbit.png'),
('Rocky', 7200000, 'Dog', 'Siberian Husky', 4, false, '/images/husky.png'),
('Chloe', 3800000, 'Cat', 'Ragdoll', 3, true, '/images/ragdoll.png'),
('Buddy', 4800000, 'Dog', 'French Bulldog', 5, true, '/images/frenchie.png'),
('Lily', 250000, 'Hamster', 'Syrian Golden', 1, true, '/images/hamster.png'),
('Bear', 11000000, 'Dog', 'Samoyed', 3, true, '/images/samoyed.png'),
('Nala', 3200000, 'Cat', 'Munchkin', 4, false, '/images/munchkin.png'),
('Duke', 5500000, 'Dog', 'Shiba Inu', 3, true, '/images/shiba.png'),
('Bong', 2200000, 'Dog', 'Vietnamese Phu Quoc Ridgeback', 4, true, '/images/phuquoc.png'),
('Mun', 1800000, 'Cat', 'Calico Domestic Shorthair', 3, true, '/images/calico.png'),
('Vang', 2500000, 'Dog', 'Bac Ha Dog', 3, true, '/images/bacha.png'),
('Bi', 950000, 'Bird', 'Cockatiel', 5, true, '/images/cockatiel.png'),
('Mochi', 4600000, 'Cat', 'Bengal', 4, true, '/images/bengal.png'),
('Simba', 7800000, 'Dog', 'Pomeranian', 2, false, '/images/pom.png'),
('Kiki', 3100000, 'Dog', 'Dachshund', 3, true, '/images/dachshund.png');

-- 5. Seed Products (18 retail items; includes 5 items with stock <= 5 for Low-Stock Alerts)
INSERT INTO products (name, price, category, stock) VALUES 
('Royal Canin Mini Adult 2kg', 320000, 'Food', 25),
('Whiskas Tuna Cat Food 1.2kg', 145000, 'Food', 40),
('Leather Dog Collar (Medium)', 85000, 'Accessory', 4),        -- Low stock alert!
('Multi-Level Cat Scratching Post', 450000, 'Accessory', 3),     -- Low stock alert!
('Organic Oatmeal Pet Shampoo 500ml', 150000, 'Care', 22),
('Stainless Steel Double Pet Bowl', 95000, 'Accessory', 30),
('Pedigree Beef & Vegetable 3kg', 240000, 'Food', 18),
('Retractable Dog Leash 5m', 180000, 'Accessory', 2),           -- Low stock alert!
('Bentonite Lavender Cat Litter 10L', 130000, 'Care', 35),
('Plush Squeaky Bone Toy', 65000, 'Toy', 50),
('Portable Pet Travel Carrier', 380000, 'Accessory', 5),         -- Low stock alert!
('Salmon Oil Skin & Coat Supplement', 290000, 'Care', 15),
('Me-O Seafood Cat Food 1.5kg', 135000, 'Food', 28),
('Smart Automatic Pet Feeder', 1250000, 'Accessory', 4),         -- Low stock alert!
('Dental Chew Sticks for Dogs (Pack 12)', 110000, 'Food', 32),
('Soft Fleece Pet Bed (Large)', 340000, 'Accessory', 14),
('Ear & Eye Gentle Cleaning Wipes', 75000, 'Care', 26),
('Interactive Laser Cat Toy', 120000, 'Toy', 19);

-- 6. Seed Historical Orders across the last 10 days (Rich chart data)
INSERT INTO orders (customer_id, total_amount, order_date) VALUES 
(1,  3120000, CURRENT_DATE - INTERVAL '9 days'),
(2,  1585000, CURRENT_DATE - INTERVAL '8 days'),
(3,  7440000, CURRENT_DATE - INTERVAL '7 days'),
(4,  585000,  CURRENT_DATE - INTERVAL '6 days'),
(5,  3460000, CURRENT_DATE - INTERVAL '5 days'),
(6,  895000,  CURRENT_DATE - INTERVAL '4 days'),
(7,  8090000, CURRENT_DATE - INTERVAL '3 days'),
(8,  1490000, CURRENT_DATE - INTERVAL '2 days'),
(9,  4160000, CURRENT_DATE - INTERVAL '1 day'),
(10, 1250000, CURRENT_DATE);

-- 7. Seed Order Lines matching all 10 historical orders above
INSERT INTO order_lines (order_id, item_type, item_id, item_name, quantity, unit_price, subtotal) VALUES 
-- Order 1: Sold Bella (Pet ID 4) + Royal Canin
(1,  'PET',     4,  'Bella', 1, 2800000, 2800000),
(1,  'PRODUCT', 1,  'Royal Canin Mini Adult 2kg', 1, 320000, 320000),

-- Order 2: Smart Feeder + Fleece Bed
(2,  'PRODUCT', 14, 'Smart Automatic Pet Feeder', 1, 1250000, 1250000),
(2,  'PRODUCT', 16, 'Soft Fleece Pet Bed (Large)', 1, 335000, 335000),

-- Order 3: Sold Rocky (Pet ID 9) + Pedigree
(3,  'PET',     9,  'Rocky', 1, 7200000, 7200000),
(3,  'PRODUCT', 7,  'Pedigree Beef & Vegetable 3kg', 1, 240000, 240000),

-- Order 4: Cat Scratching Post + Cat Litter
(4,  'PRODUCT', 4,  'Multi-Level Cat Scratching Post', 1, 450000, 450000),
(4,  'PRODUCT', 9,  'Bentonite Lavender Cat Litter 10L', 1, 135000, 135000),

-- Order 5: Sold Nala (Pet ID 14) + 2 Cat Litter
(5,  'PET',     14, 'Nala', 1, 3200000, 3200000),
(5,  'PRODUCT', 9,  'Bentonite Lavender Cat Litter 10L', 2, 130000, 260000),

-- Order 6: 2 Pet Carriers + Cat Litter
(6,  'PRODUCT', 11, 'Portable Pet Travel Carrier', 2, 380000, 760000),
(6,  'PRODUCT', 9,  'Bentonite Lavender Cat Litter 10L', 1, 135000, 135000),

-- Order 7: Sold Simba (Pet ID 21) + Salmon Oil
(7,  'PET',     21, 'Simba', 1, 7800000, 7800000),
(7,  'PRODUCT', 12, 'Salmon Oil Skin & Coat Supplement', 1, 290000, 290000),

-- Order 8: Smart Feeder + Pedigree
(8,  'PRODUCT', 14, 'Smart Automatic Pet Feeder', 1, 1250000, 1250000),
(8,  'PRODUCT', 7,  'Pedigree Beef & Vegetable 3kg', 1, 240000, 240000),

-- Order 9: High value retail order
(9,  'PRODUCT', 14, 'Smart Automatic Pet Feeder', 3, 1250000, 3750000),
(9,  'PRODUCT', 15, 'Dental Chew Sticks for Dogs (Pack 12)', 2, 110000, 220000),
(9,  'PRODUCT', 6,  'Stainless Steel Double Pet Bowl', 2, 95000, 190000),

-- Order 10: Today's sales
(10, 'PRODUCT', 7,  'Pedigree Beef & Vegetable 3kg', 4, 240000, 960000),
(10, 'PRODUCT', 12, 'Salmon Oil Skin & Coat Supplement', 1, 290000, 290000);
