INSERT INTO roles (name) VALUES ('ROLE_RESTAURANT_ADMIN'), ('ROLE_WAITER');

INSERT INTO users (username, password, name) VALUES ('admin', 'admin123', 'Restaurant Admin');
INSERT INTO users (username, password, name) VALUES ('waiter', 'waiter123', 'Waiter');

INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);

INSERT INTO categories (name, description) VALUES ('Appetizers', 'Starters and small plates');
INSERT INTO categories (name, description) VALUES ('Main Courses', 'Primary dishes');
INSERT INTO categories (name, description) VALUES ('Desserts', 'Sweet treats');

INSERT INTO menu_items (name, description, price, image_url, available, category_id) VALUES ('Caesar Salad', 'Fresh romaine lettuce with Caesar dressing', 12.99, 'salad.jpg', true, 1);
INSERT INTO menu_items (name, description, price, image_url, available, category_id) VALUES ('Grilled Chicken', 'Herb-marinated grilled chicken breast', 18.99, 'chicken.jpg', true, 2);
INSERT INTO menu_items (name, description, price, image_url, available, category_id) VALUES ('Chocolate Cake', 'Rich chocolate cake with frosting', 8.99, 'cake.jpg', true, 3);