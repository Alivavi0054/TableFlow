INSERT INTO roles (name) VALUES ('ROLE_RESTAURANT_ADMIN'), ('ROLE_WAITER');

INSERT INTO users (username, password, name) VALUES ('admin', 'admin123', 'Restaurant Admin');
INSERT INTO users (username, password, name) VALUES ('waiter', 'waiter123', 'Waiter');

INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);