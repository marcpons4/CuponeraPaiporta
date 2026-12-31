DROP DATABASE IF EXISTS cuponera_paiporta;
CREATE DATABASE cuponera_paiporta;
USE cuponera_paiporta;

CREATE TABLE comercios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    wp_id BIGINT UNSIGNED NOT NULL UNIQUE,
    titulo_wp VARCHAR(255) NOT NULL,
    
    -- Datos principales y dirección (los NOT NULL coinciden con tus campos obligatorios *)
    nombre_comercial VARCHAR(255) NOT NULL,
    tipo_de_via VARCHAR(50) NOT NULL,
    direccion VARCHAR(255) NOT NULL,
    numero VARCHAR(20) NOT NULL,
    piso VARCHAR(20) NULL,
    puerta VARCHAR(20) NULL,
    municipio VARCHAR(100) NOT NULL,
    codigo_postal VARCHAR(10) NOT NULL,
    provincia VARCHAR(100) NOT NULL,
    
    -- Contacto y enlaces
    telefono_1 VARCHAR(25) NOT NULL,
    telefono_2 VARCHAR(25) NULL,
    whatsapp VARCHAR(25) NULL,
    email VARCHAR(255) NOT NULL,
    web VARCHAR(500) NOT NULL,
    
    -- Descripciones largas (Áreas de texto)
    descripcion_comercio TEXT NOT NULL,
    horario TEXT NOT NULL,
    accesibilidades TEXT NULL,
	
    -- Coordenadas
    latitud DECIMAL(10,8) NULL,
    longitud DECIMAL(10,8) NULL,
    
    -- Control de fechas automático
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;