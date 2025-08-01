INSERT INTO users(id, username, password)
VALUES (1, 'admin', '$2a$10$tsXTqLug0brd6r.1.K8T2uGvoNSOK5RzeA6Yq6lZi/32wTfA6YIwe');

INSERT INTO users_roles (user_id, role_id) VALUES (1, 2);
