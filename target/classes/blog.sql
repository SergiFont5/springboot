-- Base de datos: blog
-- Modelo de datos para publicaciones y comentarios

USE blog;

-- Eliminar tablas si existen (para reimportar)
DROP TABLE IF EXISTS comentario;
DROP TABLE IF EXISTS publicacion;

-- Tabla: publicacion
CREATE TABLE publicacion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    contenido TEXT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_fecha_creacion (fecha_creacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla: comentario
CREATE TABLE comentario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    contenido TEXT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_publicacion BIGINT NOT NULL,
    FOREIGN KEY (id_publicacion) REFERENCES publicacion(id) ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_publicacion (id_publicacion),
    INDEX idx_fecha_creacion (fecha_creacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Datos de ejemplo (opcional)
INSERT INTO publicacion (titulo, contenido) VALUES
('Primera publicación', 'Este es el contenido de la primera publicación del blog.'),
('Segunda publicación', 'Contenido interesante de la segunda publicación.'),
('Tercera publicación', 'Más contenido para el blog en esta tercera publicación.');

INSERT INTO comentario (contenido, id_publicacion) VALUES
('Excelente artículo!', 1),
('Muy interesante, gracias por compartir', 1),
('Me gustaría saber más sobre este tema', 1),
('Buen contenido', 2),
('Totalmente de acuerdo', 2),
('Gran publicación!', 3);
