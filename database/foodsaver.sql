CREATE DATABASE IF NOT EXISTS foodsaver;
USE foodsaver;

DROP TABLE IF EXISTS menu_items;
DROP TABLE IF EXISTS restaurants;
DROP TABLE IF EXISTS customers;

CREATE TABLE restaurants (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    location VARCHAR(100) NOT NULL,
    delivery_fee DECIMAL(10,2) NOT NULL DEFAULT 0.00
);

CREATE TABLE menu_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    restaurant_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(60) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    serving_size INT NOT NULL DEFAULT 1,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(id) ON DELETE CASCADE,
    UNIQUE KEY unique_restaurant_item (restaurant_id, name)
);

INSERT INTO restaurants (name, location, delivery_fee) VALUES
('Spice Route', 'City Center', 25.00),
('Bite Corner', 'Lake Road', 15.00),
('Urban Plate', 'Tech Park', 30.00),
('Anbu Local Meals', 'Main Bazaar', 10.00),
-- 5 New Restaurants
('Dragon Wok', 'MG Road', 20.00),
('Royal Tandoor', 'Anna Nagar', 25.00),
('Lotus Bowl', 'Park Street', 18.00),
('Curry House', 'Market Square', 12.00),
('Golden Bamboo', 'Riverfront', 22.00);

INSERT INTO menu_items (restaurant_id, name, category, price, serving_size) VALUES
-- Existing 8 Menu Items (across all 9 restaurants)
(1, 'Burger', 'Fast Food', 120.00, 1),
(2, 'Burger', 'Fast Food', 100.00, 1),
(3, 'Burger', 'Fast Food', 150.00, 2),
(4, 'Burger', 'Fast Food', 85.00, 1),
(5, 'Burger', 'Fast Food', 110.00, 1),
(6, 'Burger', 'Fast Food', 125.00, 1),
(7, 'Burger', 'Fast Food', 105.00, 1),
(8, 'Burger', 'Fast Food', 95.00, 1),
(9, 'Burger', 'Fast Food', 115.00, 1),

(1, 'Pizza', 'Italian', 220.00, 1),
(2, 'Pizza', 'Italian', 190.00, 1),
(3, 'Pizza', 'Italian', 210.00, 1),
(4, 'Pizza', 'Italian', 175.00, 1),
(5, 'Pizza', 'Italian', 200.00, 1),
(6, 'Pizza', 'Italian', 230.00, 1),
(7, 'Pizza', 'Italian', 195.00, 1),
(8, 'Pizza', 'Italian', 180.00, 1),
(9, 'Pizza', 'Italian', 205.00, 1),

(1, 'French Fries', 'Sides', 80.00, 1),
(2, 'French Fries', 'Sides', 70.00, 1),
(3, 'French Fries', 'Sides', 75.00, 1),
(4, 'French Fries', 'Sides', 60.00, 1),
(5, 'French Fries', 'Sides', 75.00, 1),
(6, 'French Fries', 'Sides', 85.00, 1),
(7, 'French Fries', 'Sides', 65.00, 1),
(8, 'French Fries', 'Sides', 60.00, 1),
(9, 'French Fries', 'Sides', 70.00, 1),

(1, 'Biryani', 'Indian', 180.00, 1),
(2, 'Biryani', 'Indian', 170.00, 1),
(3, 'Biryani', 'Indian', 160.00, 1),
(4, 'Biryani', 'Indian', 130.00, 1),
(5, 'Biryani', 'Indian', 175.00, 1),
(6, 'Biryani', 'Indian', 240.00, 2),
(7, 'Biryani', 'Indian', 165.00, 1),
(8, 'Biryani', 'Indian', 145.00, 1),
(9, 'Biryani', 'Indian', 185.00, 1),

(1, 'Sandwich', 'Fast Food', 90.00, 1),
(2, 'Sandwich', 'Fast Food', 85.00, 1),
(3, 'Sandwich', 'Fast Food', 95.00, 1),
(4, 'Sandwich', 'Fast Food', 70.00, 1),
(5, 'Sandwich', 'Fast Food', 88.00, 1),
(6, 'Sandwich', 'Fast Food', 92.00, 1),
(7, 'Sandwich', 'Fast Food', 80.00, 1),
(8, 'Sandwich', 'Fast Food', 75.00, 1),
(9, 'Sandwich', 'Fast Food', 85.00, 1),

(1, 'Chicken Rice', 'Indian', 150.00, 1),
(2, 'Chicken Rice', 'Indian', 140.00, 1),
(3, 'Chicken Rice', 'Indian', 165.00, 1),
(4, 'Chicken Rice', 'Indian', 110.00, 1),
(5, 'Chicken Rice', 'Indian', 135.00, 1),
(6, 'Chicken Rice', 'Indian', 155.00, 1),
(7, 'Chicken Rice', 'Indian', 145.00, 1),
(8, 'Chicken Rice', 'Indian', 120.00, 1),
(9, 'Chicken Rice', 'Indian', 140.00, 1),

(1, 'Veg Meals', 'Meals', 130.00, 1),
(2, 'Veg Meals', 'Meals', 120.00, 1),
(3, 'Veg Meals', 'Meals', 145.00, 1),
(4, 'Veg Meals', 'Meals', 90.00, 1),
(5, 'Veg Meals', 'Meals', 125.00, 1),
(6, 'Veg Meals', 'Meals', 140.00, 1),
(7, 'Veg Meals', 'Meals', 115.00, 1),
(8, 'Veg Meals', 'Meals', 100.00, 1),
(9, 'Veg Meals', 'Meals', 130.00, 1),

(1, 'Lemon Juice', 'Beverages', 45.00, 1),
(2, 'Lemon Juice', 'Beverages', 40.00, 1),
(3, 'Lemon Juice', 'Beverages', 50.00, 1),
(4, 'Lemon Juice', 'Beverages', 30.00, 1),
(5, 'Lemon Juice', 'Beverages', 40.00, 1),
(6, 'Lemon Juice', 'Beverages', 45.00, 1),
(7, 'Lemon Juice', 'Beverages', 35.00, 1),
(8, 'Lemon Juice', 'Beverages', 30.00, 1),
(9, 'Lemon Juice', 'Beverages', 40.00, 1),

-- 5 New Chinese Menu Items
(1, 'Veg Fried Rice', 'Chinese', 140.00, 1),
(2, 'Veg Fried Rice', 'Chinese', 130.00, 1),
(3, 'Veg Fried Rice', 'Chinese', 155.00, 1),
(4, 'Veg Fried Rice', 'Chinese', 105.00, 1),
(5, 'Veg Fried Rice', 'Chinese', 180.00, 2),
(6, 'Veg Fried Rice', 'Chinese', 145.00, 1),
(7, 'Veg Fried Rice', 'Chinese', 125.00, 1),
(8, 'Veg Fried Rice', 'Chinese', 115.00, 1),
(9, 'Veg Fried Rice', 'Chinese', 135.00, 1),

(1, 'Hakka Noodles', 'Chinese', 150.00, 1),
(2, 'Hakka Noodles', 'Chinese', 135.00, 1),
(3, 'Hakka Noodles', 'Chinese', 160.00, 1),
(4, 'Hakka Noodles', 'Chinese', 110.00, 1),
(5, 'Hakka Noodles', 'Chinese', 125.00, 1),
(6, 'Hakka Noodles', 'Chinese', 155.00, 1),
(7, 'Hakka Noodles', 'Chinese', 190.00, 2),
(8, 'Hakka Noodles', 'Chinese', 120.00, 1),
(9, 'Hakka Noodles', 'Chinese', 140.00, 1),

(1, 'Chilli Chicken', 'Chinese', 190.00, 1),
(2, 'Chilli Chicken', 'Chinese', 175.00, 1),
(3, 'Chilli Chicken', 'Chinese', 210.00, 1),
(4, 'Chilli Chicken', 'Chinese', 150.00, 1),
(5, 'Chilli Chicken', 'Chinese', 170.00, 1),
(6, 'Chilli Chicken', 'Chinese', 195.00, 1),
(7, 'Chilli Chicken', 'Chinese', 165.00, 1),
(8, 'Chilli Chicken', 'Chinese', 155.00, 1),
(9, 'Chilli Chicken', 'Chinese', 260.00, 2),

(1, 'Gobi Manchurian', 'Chinese', 135.00, 1),
(2, 'Gobi Manchurian', 'Chinese', 125.00, 1),
(3, 'Gobi Manchurian', 'Chinese', 145.00, 1),
(4, 'Gobi Manchurian', 'Chinese', 95.00, 1),
(5, 'Gobi Manchurian', 'Chinese', 120.00, 1),
(6, 'Gobi Manchurian', 'Chinese', 140.00, 1),
(7, 'Gobi Manchurian', 'Chinese', 115.00, 1),
(8, 'Gobi Manchurian', 'Chinese', 105.00, 1),
(9, 'Gobi Manchurian', 'Chinese', 130.00, 1),

(1, 'Spring Rolls', 'Chinese', 110.00, 2),
(2, 'Spring Rolls', 'Chinese', 100.00, 2),
(3, 'Spring Rolls', 'Chinese', 120.00, 2),
(4, 'Spring Rolls', 'Chinese', 80.00, 2),
(5, 'Spring Rolls', 'Chinese', 95.00, 2),
(6, 'Spring Rolls', 'Chinese', 115.00, 2),
(7, 'Spring Rolls', 'Chinese', 90.00, 2),
(8, 'Spring Rolls', 'Chinese', 85.00, 2),
(9, 'Spring Rolls', 'Chinese', 140.00, 4),

-- 5 New Indian Menu Items
(1, 'Butter Chicken', 'Indian', 220.00, 1),
(2, 'Butter Chicken', 'Indian', 200.00, 1),
(3, 'Butter Chicken', 'Indian', 240.00, 1),
(4, 'Butter Chicken', 'Indian', 170.00, 1),
(5, 'Butter Chicken', 'Indian', 210.00, 1),
(6, 'Butter Chicken', 'Indian', 300.00, 2),
(7, 'Butter Chicken', 'Indian', 205.00, 1),
(8, 'Butter Chicken', 'Indian', 180.00, 1),
(9, 'Butter Chicken', 'Indian', 215.00, 1),

(1, 'Paneer Tikka', 'Indian', 185.00, 1),
(2, 'Paneer Tikka', 'Indian', 170.00, 1),
(3, 'Paneer Tikka', 'Indian', 195.00, 1),
(4, 'Paneer Tikka', 'Indian', 145.00, 1),
(5, 'Paneer Tikka', 'Indian', 175.00, 1),
(6, 'Paneer Tikka', 'Indian', 190.00, 1),
(7, 'Paneer Tikka', 'Indian', 165.00, 1),
(8, 'Paneer Tikka', 'Indian', 155.00, 1),
(9, 'Paneer Tikka', 'Indian', 180.00, 1),

(1, 'Masala Dosa', 'Indian', 85.00, 1),
(2, 'Masala Dosa', 'Indian', 75.00, 1),
(3, 'Masala Dosa', 'Indian', 95.00, 1),
(4, 'Masala Dosa', 'Indian', 55.00, 1),
(5, 'Masala Dosa', 'Indian', 80.00, 1),
(6, 'Masala Dosa', 'Indian', 90.00, 1),
(7, 'Masala Dosa', 'Indian', 70.00, 1),
(8, 'Masala Dosa', 'Indian', 60.00, 1),
(9, 'Masala Dosa', 'Indian', 80.00, 1),

(1, 'Tandoori Roti', 'Indian', 30.00, 1),
(2, 'Tandoori Roti', 'Indian', 25.00, 1),
(3, 'Tandoori Roti', 'Indian', 35.00, 1),
(4, 'Tandoori Roti', 'Indian', 20.00, 1),
(5, 'Tandoori Roti', 'Indian', 28.00, 1),
(6, 'Tandoori Roti', 'Indian', 45.00, 2),
(7, 'Tandoori Roti', 'Indian', 25.00, 1),
(8, 'Tandoori Roti', 'Indian', 22.00, 1),
(9, 'Tandoori Roti', 'Indian', 30.00, 1),

(1, 'Mutton Rogan Josh', 'Indian', 260.00, 1),
(2, 'Mutton Rogan Josh', 'Indian', 240.00, 1),
(3, 'Mutton Rogan Josh', 'Indian', 280.00, 1),
(4, 'Mutton Rogan Josh', 'Indian', 210.00, 1),
(5, 'Mutton Rogan Josh', 'Indian', 250.00, 1),
(6, 'Mutton Rogan Josh', 'Indian', 270.00, 1),
(7, 'Mutton Rogan Josh', 'Indian', 245.00, 1),
(8, 'Mutton Rogan Josh', 'Indian', 220.00, 1),
(9, 'Mutton Rogan Josh', 'Indian', 255.00, 1);

CREATE TABLE customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(64) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO customers (email, password_hash) VALUES
('customer@foodsaver.com', SHA2('foodsaver123', 256));