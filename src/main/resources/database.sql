/*
  Script de creación de base de datos para Level Up Store
  Este script crea el esquema, tablas, usuarios y
  carga datos de ejemplo para la tienda de videojuegos,
  consolas y accesorios.
*/

-- Sección de administración
drop database if exists levelupstore;
drop user if exists usuario_prueba;
drop user if exists usuario_reportes;

-- Creación del esquema
CREATE database levelupstore
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

-- Creación de usuarios
create user 'usuario_prueba'@'%' identified by 'Usuar1o_Clave.';
create user 'usuario_reportes'@'%' identified by 'Usuar1o_Reportes.';

-- Asignación de permisos
grant select, insert, update, delete on levelupstore.* to 'usuario_prueba'@'%';
grant select on levelupstore.* to 'usuario_reportes'@'%';
flush privileges;

use levelupstore;

-- Tabla de categorías
create table categoria (
  id_categoria INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(50) NOT NULL,
  ruta_imagen VARCHAR(1024),
  activo BOOLEAN,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_categoria),
  UNIQUE (descripcion),
  INDEX ndx_descripcion (descripcion)
) ENGINE = InnoDB;

-- Tabla de plataformas
create table plataforma (
  id_plataforma INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(50) NOT NULL,
  ruta_imagen VARCHAR(1024),
  activo BOOLEAN,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_plataforma),
  UNIQUE (descripcion),
  INDEX ndx_plataforma_descripcion (descripcion)
) ENGINE = InnoDB;

-- Tabla de artículos
create table articulo (
  id_articulo INT NOT NULL AUTO_INCREMENT,
  id_categoria INT NOT NULL,
  id_plataforma INT NOT NULL,
  descripcion VARCHAR(75) NOT NULL,
  detalle TEXT,
  precio DECIMAL(12,2) CHECK (precio >= 0),
  existencias INT UNSIGNED CHECK (existencias >= 0),
  ruta_imagen VARCHAR(1024),
  destacado BOOLEAN,
  activo BOOLEAN,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_articulo),
  UNIQUE (descripcion),
  INDEX ndx_articulo_descripcion (descripcion),
  INDEX ndx_articulo_categoria (id_categoria),
  INDEX ndx_articulo_plataforma (id_plataforma),
  FOREIGN KEY fk_articulo_categoria (id_categoria) REFERENCES categoria(id_categoria),
  FOREIGN KEY fk_articulo_plataforma (id_plataforma) REFERENCES plataforma(id_plataforma)
) ENGINE = InnoDB;

-- Tabla de usuarios
create table usuario (
  id_usuario INT NOT NULL AUTO_INCREMENT,
  username VARCHAR(30) NOT NULL UNIQUE,
  password VARCHAR(512) NOT NULL,
  nombre VARCHAR(30) NOT NULL,
  apellidos VARCHAR(50) NOT NULL,
  correo VARCHAR(75) NULL UNIQUE,
  telefono VARCHAR(25) NULL,
  ruta_imagen VARCHAR(1024),
  activo BOOLEAN,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_usuario),
  CHECK (correo REGEXP '^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$'),
  INDEX ndx_usuario_username (username)
) ENGINE = InnoDB;

-- Tabla de pedidos
create table pedido (
  id_pedido INT NOT NULL AUTO_INCREMENT,
  id_usuario INT NOT NULL,
  fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  total DECIMAL(12,2) CHECK (total >= 0),
  estado ENUM('Pendiente', 'Pagado', 'Enviado', 'Cancelado') NOT NULL,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_pedido),
  INDEX ndx_pedido_usuario (id_usuario),
  FOREIGN KEY fk_pedido_usuario (id_usuario) REFERENCES usuario(id_usuario)
) ENGINE = InnoDB;

-- Tabla de detalle de pedidos
create table detalle_pedido (
  id_detalle_pedido INT NOT NULL AUTO_INCREMENT,
  id_pedido INT NOT NULL,
  id_articulo INT NOT NULL,
  precio_historico DECIMAL(12,2) CHECK (precio_historico >= 0),
  cantidad INT UNSIGNED CHECK (cantidad > 0),
  subtotal DECIMAL(12,2) CHECK (subtotal >= 0),
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_detalle_pedido),
  INDEX ndx_detalle_pedido (id_pedido),
  INDEX ndx_detalle_articulo (id_articulo),
  FOREIGN KEY fk_detalle_pedido (id_pedido) REFERENCES pedido(id_pedido),
  FOREIGN KEY fk_detalle_articulo (id_articulo) REFERENCES articulo(id_articulo)
) ENGINE = InnoDB;

-- Tabla de roles
create table rol (
  id_rol INT NOT NULL AUTO_INCREMENT,
  rol VARCHAR(20) UNIQUE,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_rol)
) ENGINE = InnoDB;

-- Tabla de relación entre usuarios y roles
create table usuario_rol (
  id_usuario INT NOT NULL,
  id_rol INT NOT NULL,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id_usuario, id_rol),
  FOREIGN KEY fk_usuario_rol_usuario (id_usuario) REFERENCES usuario(id_usuario),
  FOREIGN KEY fk_usuario_rol_rol (id_rol) REFERENCES rol(id_rol)
) ENGINE = InnoDB;

-- Inserción de categorías
insert into categoria (descripcion, ruta_imagen, activo) values
('Videojuegos', 'https://images.unsplash.com/photo-1550745165-9bc0b252726f', true),
('Consolas', 'https://images.unsplash.com/photo-1606144042614-b2417e99c4e3', true),
('Accesorios', 'https://images.unsplash.com/photo-1593305841991-05c297ba4575', true),
('Tarjetas Digitales', 'https://images.unsplash.com/photo-1563013544-824ae1b704d3', true);

-- Inserción de plataformas
insert into plataforma (descripcion, ruta_imagen, activo) values
('PlayStation', 'https://images.unsplash.com/photo-1607853202273-797f1c22a38e', true),
('Xbox', 'https://images.unsplash.com/photo-1621259182978-fbf93132d53d', true),
('Nintendo', 'https://images.unsplash.com/photo-1578303512597-81e6cc155b3e', true),
('PC', 'https://images.unsplash.com/photo-1587202372775-e229f172b9d7', true);
('Multiplataforma', 'https://images.unsplash.com/photo-1511512578047-dfb367046420', true);

-- Inserción de usuarios
insert into usuario (username, password, nombre, apellidos, correo, telefono, ruta_imagen, activo) values
('admin', '123', 'Administrador', 'Level Up', 'admin@levelupstore.com', '8888-0001', null, true),
('cliente', '123', 'Cliente', 'Demo', 'cliente@levelupstore.com', '8888-0002', null, true);

-- Inserción de artículos
insert into articulo (id_categoria, id_plataforma, descripcion, detalle, precio, existencias, ruta_imagen, destacado, activo) values
(1, 1, 'God of War Ragnarok', 'Videojuego de acción y aventura para PlayStation.', 37900, 12, 'https://images.unsplash.com/photo-1542751371-adc38448a05e', true, true),
(1, 2, 'Halo Infinite', 'Videojuego de disparos y ciencia ficción para Xbox.', 32900, 10, 'https://images.unsplash.com/photo-1511512578047-dfb367046420', true, true),
(1, 3, 'The Legend of Zelda', 'Aventura de mundo abierto para Nintendo.', 39900, 8, 'https://images.unsplash.com/photo-1493711662062-fa541adb3fc8', true, true),
(2, 1, 'PlayStation 5', 'Consola de nueva generación con control DualSense.', 389000, 5, 'https://images.unsplash.com/photo-1606813907291-d86efa9b94db', true, true),
(2, 2, 'Xbox Series X', 'Consola Xbox de alto rendimiento.', 369000, 4, 'https://images.unsplash.com/photo-1621259182978-fbf93132d53d', true, true),
(3, 1, 'Control DualSense', 'Control inalámbrico para PlayStation 5.', 44900, 15, 'https://images.unsplash.com/photo-1600080972464-8e5f35f63d08', false, true),
(3, 2, 'Control Xbox Wireless', 'Control inalámbrico compatible con Xbox y PC.', 42900, 15, 'https://images.unsplash.com/photo-1605901309584-818e25960a8f', false, true),
(4, 4, 'Tarjeta Steam 25 USD', 'Tarjeta digital para compras en Steam.', 13500, 20, 'https://images.unsplash.com/photo-1563013544-824ae1b704d3', false, true);

-- Inserción de pedidos
insert into pedido (id_usuario, total, estado) values
(2, 70800, 'Pagado'),
(2, 389000, 'Pendiente');

-- Inserción de detalle de pedidos
insert into detalle_pedido (id_pedido, id_articulo, precio_historico, cantidad, subtotal) values
(1, 1, 37900, 1, 37900),
(1, 2, 32900, 1, 32900),
(2, 4, 389000, 1, 389000);

-- Inserción de roles
insert into rol (rol) values
('ADMIN'),
('CLIENTE');

-- Asignación de roles a usuarios
insert into usuario_rol (id_usuario, id_rol) values
(1, 1),
(2, 2);
