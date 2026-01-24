INSERT INTO roles (name) VALUES ('ROLE_RESTAURANT_ADMIN'), ('ROLE_WAITER'), ('ROLE_ADD_PRODUCT');

INSERT INTO users (username, password, name) VALUES ('admin', 'admin123', 'Restaurant Admin');
INSERT INTO users (username, password, name) VALUES ('waiter', 'waiter123', 'Waiter');

INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);
INSERT INTO user_roles (user_id, role_id) VALUES (1, 3);
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);

INSERT INTO tables (table_number, capacity, available) VALUES ('Table 1', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 2', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 3', 6, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 4', 8, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 5', 2, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 6', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 7', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 8', 6, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 9', 8, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 10', 2, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 11', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 12', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 13', 6, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 14', 8, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 15', 2, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 16', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 17', 4, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 18', 6, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 19', 8, true);
INSERT INTO tables (table_number, capacity, available) VALUES ('Table 20', 2, true);

-- Categories
INSERT INTO categories (name) VALUES ('Appetizers');
INSERT INTO categories (name) VALUES ('Main Courses');
INSERT INTO categories (name) VALUES ('Desserts');
INSERT INTO categories (name) VALUES ('Beverages');
INSERT INTO categories (name) VALUES ('Salads');

-- Menu Items - Appetizers (category_id = 1)
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Bruschetta', 'Toasted bread with tomato and garlic', 8.99, 1);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Spring Rolls', 'Crispy vegetable spring rolls with sweet sauce', 7.99, 1);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Calamari Fritti', 'Fried squid with marinara sauce', 10.99, 1);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Mozzarella Sticks', 'Golden fried mozzarella with marinara', 6.99, 1);

-- Menu Items - Main Courses (category_id = 2)
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Spaghetti Carbonara', 'Creamy pasta with bacon and eggs', 14.99, 2);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Grilled Salmon', 'Fresh salmon with lemon butter sauce', 18.99, 2);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Chicken Parmesan', 'Breaded chicken with marinara and cheese', 15.99, 2);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Beef Steak', 'Premium cut beef steak with garlic butter', 24.99, 2);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Pasta Primavera', 'Fresh pasta with seasonal vegetables', 12.99, 2);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Risotto Mushroom', 'Creamy risotto with wild mushrooms', 13.99, 2);

-- Menu Items - Desserts (category_id = 3)
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Tiramisu', 'Classic Italian dessert with mascarpone', 7.99, 3);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Chocolate Lava Cake', 'Warm chocolate cake with molten center', 8.99, 3);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Panna Cotta', 'Silky smooth Italian custard', 6.99, 3);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Cheesecake', 'New York style cheesecake with berries', 7.99, 3);

-- Menu Items - Beverages (category_id = 4)
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Espresso', 'Strong Italian espresso', 2.99, 4);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Cappuccino', 'Espresso with steamed milk and foam', 3.99, 4);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Iced Tea', 'Fresh iced tea with lemon', 2.99, 4);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Soft Drink', 'Assorted sodas and soft drinks', 2.49, 4);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Wine Glass', 'Selection of red, white, and rose wines', 5.99, 4);

-- Menu Items - Salads (category_id = 5)
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Caesar Salad', 'Romaine lettuce with parmesan and croutons', 9.99, 5);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Greek Salad', 'Fresh vegetables with feta cheese', 10.99, 5);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Garden Salad', 'Mixed greens with seasonal vegetables', 8.99, 5);
INSERT INTO menu_items (name, description, price, category_id) VALUES ('Caprese Salad', 'Tomato, mozzarella, and basil', 9.99, 5);