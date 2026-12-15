CREATE DATABASE IF NOT EXISTS doryn CHARACTER SET utf8mb4;
USE doryn;
CREATE TABLE propietario (
 id_propietario INT AUTO_INCREMENT PRIMARY KEY,
 rut VARCHAR(12) NOT NULL UNIQUE CHECK (CHAR_LENGTH(rut) IN (9,10) AND SUBSTRING(rut, CHAR_LENGTH(rut)-1, 1)='-'),
 nombre VARCHAR(100) NOT NULL CHECK (CHAR_LENGTH(TRIM(nombre)) BETWEEN 3 AND 100),
 correo VARCHAR(150) NOT NULL,
 telefono CHAR(9) NOT NULL CHECK (CHAR_LENGTH(telefono)=9)
) ENGINE=InnoDB;
CREATE TABLE gimnasio (
 codigo VARCHAR(12) PRIMARY KEY CHECK (CHAR_LENGTH(codigo)=12 AND codigo LIKE 'DOR-GYM-____'),
 id_propietario INT NOT NULL,
 nombre_comercial VARCHAR(80) NOT NULL CHECK (CHAR_LENGTH(TRIM(nombre_comercial)) BETWEEN 3 AND 80),
 direccion VARCHAR(120) NOT NULL CHECK (CHAR_LENGTH(TRIM(direccion)) BETWEEN 5 AND 120),
 correo_contacto VARCHAR(150) NOT NULL,
 telefono_contacto CHAR(9) NOT NULL CHECK (CHAR_LENGTH(telefono_contacto)=9),
 fecha_incorporacion DATE NOT NULL,
 estado VARCHAR(30) NOT NULL DEFAULT 'Pendiente de aprobación' CHECK (estado IN ('Pendiente de aprobación','Activo','Suspendido','Dado de baja')),
 tipo VARCHAR(30) NOT NULL,
 superficie INT, capacidad INT, sucursales INT, administracion_centralizada BOOLEAN, cantidad_planes INT,
 FOREIGN KEY (id_propietario) REFERENCES propietario(id_propietario) ON DELETE RESTRICT,
 CHECK ((tipo='Gimnasio independiente' AND superficie IS NOT NULL AND superficie BETWEEN 40 AND 2500 AND capacidad IS NOT NULL AND capacidad BETWEEN 15 AND 500 AND sucursales IS NULL AND administracion_centralizada IS NULL AND cantidad_planes IS NULL) OR
 (tipo='Cadena de gimnasios' AND superficie IS NULL AND capacidad IS NULL AND sucursales IS NOT NULL AND sucursales BETWEEN 2 AND 50 AND administracion_centralizada IS NOT NULL AND administracion_centralizada IN (0,1) AND cantidad_planes IS NOT NULL AND cantidad_planes BETWEEN 1 AND 20))
) ENGINE=InnoDB;
INSERT INTO propietario (rut,nombre,correo,telefono) VALUES ('11111111-1','Carlos Prueba','carlos@example.com','911111111'),('22222222-2','Daniela Prueba','daniela@example.com','922222222');
INSERT INTO gimnasio (codigo,id_propietario,nombre_comercial,direccion,correo_contacto,telefono_contacto,fecha_incorporacion,tipo,superficie,capacidad) VALUES
('DOR-GYM-0001',1,'Titan Fitness','Calle Uno 123','titan@example.com','911111111','2026-12-08','Gimnasio independiente',150,80),
('DOR-GYM-0002',1,'Power Gym','Calle Dos 123','power@example.com','911111112','2026-12-08','Gimnasio independiente',200,150),
('DOR-GYM-0004',2,'Iron Fitness','Calle Tres 123','iron@example.com','922222222','2026-12-08','Gimnasio independiente',120,60);
INSERT INTO gimnasio (codigo,id_propietario,nombre_comercial,direccion,correo_contacto,telefono_contacto,fecha_incorporacion,tipo,sucursales,administracion_centralizada,cantidad_planes) VALUES
('DOR-GYM-0003',1,'Olympus Gym','Calle Cuatro 123','olympus@example.com','911111113','2026-12-08','Cadena de gimnasios',3,1,4),
('DOR-GYM-0005',2,'Spartan Gym','Calle Cinco 123','spartan@example.com','922222223','2026-12-08','Cadena de gimnasios',2,1,3);
