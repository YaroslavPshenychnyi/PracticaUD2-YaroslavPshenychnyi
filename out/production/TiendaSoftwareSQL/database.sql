CREATE
DATABASE IF NOT EXISTS software_db;
USE
software_db;

CREATE TABLE software_product
(
    id           INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(100),
    developer    VARCHAR(100),
    launch_date  DATE,
    licence      VARCHAR(50),
    size_mb      DECIMAL(8, 2),
    description  VARCHAR(500)
);

CREATE TABLE ide
(
    id                 INT AUTO_INCREMENT PRIMARY KEY,
    product_id         INT,
    supported_language ENUM('JAVA', 'PYTHON', 'C++', 'MULTI'),
    support_plugins    BOOLEAN,
    FOREIGN KEY (product_id) REFERENCES software_product (id)
);

CREATE TABLE framework
(
    id               INT AUTO_INCREMENT PRIMARY KEY,
    product_id       INT,
    support_language ENUM('JAVA', 'PYTHON', 'PHP', 'MULTI'),
    current_version  VARCHAR(20),
    FOREIGN KEY (product_id) REFERENCES software_product (id)
);

CREATE TABLE devops_tool
(
    id          INT AUTO_INCREMENT PRIMARY KEY,
    product_id  INT,
    categoria   ENUM('CI/CD', 'MONITORING', 'AUTOMATION'),
    cloud_based BOOLEAN,
    FOREIGN KEY (product_id) REFERENCES software_product (id)
);