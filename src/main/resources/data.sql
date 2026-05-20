--usuarios

INSERT INTO users (username, password, email, fullname, role)
SELECT 'admin', '$2b$10$GON2.vHAfM2ADLha7EB47uKYA1XXdOkqlbxI3nMj0cx7oFkaaUpwO', 'admin@todoapp.com', 'Administrador', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO users (username, password, email, fullname, role)
SELECT 'manager', '$2b$10$KUn4TRUbuHkqFCzE59ngN.M6pjPTkHjuvB2jdWAtFC/Ca1P6sTddW', 'manager@todoapp.com', 'Gestor Principal', 'MANAGER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'manager');

INSERT INTO users (username, password, email, fullname, role)
SELECT 'user', '$2b$10$dMOrAOqbK/YpjL0MJRmqLe0CejTN82ONbvBbL0ZARqdCA1/SU7k8O', 'user@todoapp.com', 'Usuario Estándar', 'USER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user');

--categorias

INSERT INTO category (title)
SELECT 'Trabajo'
WHERE NOT EXISTS (SELECT 1 FROM category WHERE title = 'Trabajo');

INSERT INTO category (title)
SELECT 'Personal'
WHERE NOT EXISTS (SELECT 1 FROM category WHERE title = 'Personal');


--tags en user

INSERT INTO tag (name, user_id)
SELECT 'urgente', u.id FROM users u WHERE u.username = 'user'
AND NOT EXISTS (SELECT 1 FROM tag t WHERE t.name = 'urgente' AND t.user_id = u.id);

INSERT INTO tag (name, user_id)
SELECT 'pendiente', u.id FROM users u WHERE u.username = 'user'
AND NOT EXISTS (SELECT 1 FROM tag t WHERE t.name = 'pendiente' AND t.user_id = u.id);

--tareas en user

INSERT INTO task (title, description, status, priority, featured, completed, created_at, author_id, category_id)
SELECT
    'Preparar presentación del proyecto',
    'Elaborar las diapositivas y el guion para la exposición final del proyecto intermodular.',
    'IN_PROGRESS', 'HIGH', true, false, NOW(),
    u.id, c.id
FROM users u, category c
WHERE u.username = 'user' AND c.title = 'Trabajo'
AND NOT EXISTS (SELECT 1 FROM task t WHERE t.title = 'Preparar presentación del proyecto' AND t.author_id = u.id);

INSERT INTO task (title, description, status, priority, featured, completed, created_at, author_id, category_id)
SELECT
    'Renovar el carnet de biblioteca',
    'Pasar por la biblioteca municipal con el DNI para renovar el carnet anual.',
    'PENDING', 'LOW', false, false, NOW(),
    u.id, c.id
FROM users u, category c
WHERE u.username = 'user' AND c.title = 'Personal'
AND NOT EXISTS (SELECT 1 FROM task t WHERE t.title = 'Renovar el carnet de biblioteca' AND t.author_id = u.id);

--asignación

INSERT INTO task_tags (task_id, tag_id)
SELECT t.id, tg.id FROM task t, tag tg, users u
WHERE t.title = 'Preparar presentación del proyecto' AND t.author_id = u.id
AND u.username = 'user' AND tg.name = 'urgente' AND tg.user_id = u.id
AND NOT EXISTS (SELECT 1 FROM task_tags tt WHERE tt.task_id = t.id AND tt.tag_id = tg.id);

INSERT INTO task_tags (task_id, tag_id)
SELECT t.id, tg.id FROM task t, tag tg, users u
WHERE t.title = 'Renovar el carnet de biblioteca' AND t.author_id = u.id
AND u.username = 'user' AND tg.name = 'pendiente' AND tg.user_id = u.id
AND NOT EXISTS (SELECT 1 FROM task_tags tt WHERE tt.task_id = t.id AND tt.tag_id = tg.id);