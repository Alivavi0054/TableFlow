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