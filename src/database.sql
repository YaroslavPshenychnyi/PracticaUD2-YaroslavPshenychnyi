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
