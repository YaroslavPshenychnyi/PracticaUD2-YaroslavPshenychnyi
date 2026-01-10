/* =========================================================
   BASE DE DATOS
   ========================================================= */
CREATE
DATABASE IF NOT EXISTS software_db;
USE
software_db;

/* =========================================================
   TABLA PROVEEDOR
   ========================================================= */
CREATE TABLE proveedor
(
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    pais           VARCHAR(50),
    email          VARCHAR(100),
    telefono       VARCHAR(30),
    fecha_registro DATE
);

/* =========================================================
   TABLA CLIENTE
   ========================================================= */
CREATE TABLE cliente
(
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nombre     VARCHAR(100) NOT NULL,
    email      VARCHAR(100),
    tipo       ENUM('EMPRESA', 'INDIVIDUAL'),
    fecha_alta DATE,
    activo     BOOLEAN
);

/* =========================================================
   TABLA IDE
   ========================================================= */
CREATE TABLE ide
(
    id                 INT AUTO_INCREMENT PRIMARY KEY,
    product_name       VARCHAR(100),
    developer          VARCHAR(100),
    launch_date        DATE,
    licence            VARCHAR(50),
    size_mb            DECIMAL(8, 2),
    description        VARCHAR(500),

    supported_language ENUM('JAVA', 'PYTHON', 'C++', 'MULTI'),
    support_plugins    BOOLEAN,

    proveedor_id       INT,
    FOREIGN KEY (proveedor_id) REFERENCES proveedor (id)
);

/* =========================================================
   TABLA FRAMEWORK
   ========================================================= */
CREATE TABLE framework
(
    id               INT AUTO_INCREMENT PRIMARY KEY,
    product_name     VARCHAR(100),
    developer        VARCHAR(100),
    launch_date      DATE,
    licence          VARCHAR(50),
    size_mb          DECIMAL(8, 2),
    description      VARCHAR(500),

    support_language ENUM('JAVA', 'PYTHON', 'PHP', 'MULTI'),
    current_version  VARCHAR(20),

    proveedor_id     INT,
    FOREIGN KEY (proveedor_id) REFERENCES proveedor (id)
);

/* =========================================================
   TABLA DEVOPS TOOL
   ========================================================= */
CREATE TABLE devops_tool
(
    id           INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(100),
    developer    VARCHAR(100),
    launch_date  DATE,
    licence      VARCHAR(50),
    size_mb      DECIMAL(8, 2),
    description  VARCHAR(500),

    categoria    ENUM('CI/CD', 'MONITORING', 'AUTOMATION'),
    cloud_based  BOOLEAN,

    proveedor_id INT,
    FOREIGN KEY (proveedor_id) REFERENCES proveedor (id)
);

/* =========================================================
   TABLA INTERMEDIA CLIENTE_PRODUCTO (N:M)
   ========================================================= */
CREATE TABLE cliente_producto
(
    id            INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id    INT NOT NULL,
    tipo_producto ENUM('IDE', 'FRAMEWORK', 'DEVOPS') NOT NULL,
    producto_id   INT NOT NULL,
    fecha_compra  DATE,
    precio        DECIMAL(8, 2),

    FOREIGN KEY (cliente_id) REFERENCES cliente (id)
);

/* =========================================================
   STORED PROCEDURES
   ========================================================= */

DELIMITER
$$

/* Registrar compra */
CREATE PROCEDURE sp_registrar_compra(
    IN p_cliente_id INT,
    IN p_tipo_producto ENUM('IDE', 'FRAMEWORK', 'DEVOPS'),
    IN p_producto_id INT,
    IN p_precio DECIMAL (8,2)
        )
BEGIN
INSERT INTO cliente_producto (cliente_id,
                              tipo_producto,
                              producto_id,
                              fecha_compra,
                              precio)
VALUES (p_cliente_id,
        p_tipo_producto,
        p_producto_id,
        CURDATE(),
        p_precio);
END$$

/* Productos por cliente */
CREATE PROCEDURE sp_productos_por_cliente(
    IN p_cliente_id INT
)
BEGIN
SELECT *
FROM cliente_producto
WHERE cliente_id = p_cliente_id;
END$$

/* Eliminar compra */
CREATE PROCEDURE sp_eliminar_compra(
    IN p_compra_id INT
)
BEGIN
DELETE
FROM cliente_producto
WHERE id = p_compra_id;
END$$

/* Total gastado por cliente */
CREATE PROCEDURE sp_total_gastado_cliente(
    IN p_cliente_id INT
)
BEGIN
SELECT c.nombre,
       SUM(cp.precio) AS total_gastado
FROM cliente c
         JOIN cliente_producto cp ON c.id = cp.cliente_id
WHERE c.id = p_cliente_id
GROUP BY c.nombre;
END$$

DELIMITER ;