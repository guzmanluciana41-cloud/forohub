-- V2__seed_data.sql
-- Usuario admin de prueba (contraseña: 123456 en bcrypt)
INSERT INTO usuarios (nombre, email, contrasena) VALUES
('Admin Alura', 'admin@forohub.com', '$2a$10$Y4g4MkfEBPMkXFa7K5YhSO5Tq1Q1u6r8E8cE5kE6uL7rJ5tM2Kxqa'),
('Juan Pérez', 'juan@example.com', '$2a$10$Y4g4MkfEBPMkXFa7K5YhSO5Tq1Q1u6r8E8cE5kE6uL7rJ5tM2Kxqa'),
('María García', 'maria@example.com', '$2a$10$Y4g4MkfEBPMkXFa7K5YhSO5Tq1Q1u6r8E8cE5kE6uL7rJ5tM2Kxqa');

-- Cursos
INSERT INTO cursos (nombre, categoria) VALUES
('Java y Spring Boot', 'Backend'),
('React con TypeScript', 'Frontend'),
('DevOps con Docker', 'Infraestructura'),
('Python para Data Science', 'Data Science');

-- Tópicos de muestra
INSERT INTO topicos (titulo, mensaje, fecha_creacion, status, autor_id, curso_id) VALUES
('¿Cómo configurar Spring Security con JWT?', 'Estoy intentando implementar autenticación con JWT en mi proyecto Spring Boot pero me aparece error 403 en todos mis endpoints. ¿Alguien puede ayudarme?', NOW(), 'ABIERTO', 2, 1),
('Error al hacer deploy con Docker Compose', 'Mi aplicación Spring Boot no conecta con MySQL cuando uso Docker Compose. El contenedor inicia pero no puede alcanzar la base de datos.', NOW(), 'ABIERTO', 3, 3),
('Diferencia entre useState y useReducer', '¿Cuándo es mejor usar useReducer en lugar de useState en React? Tengo un formulario con muchos campos y no sé cuál elegir.', NOW(), 'RESPONDIDO', 2, 2);
