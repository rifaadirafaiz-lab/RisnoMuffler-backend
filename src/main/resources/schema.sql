CREATE TABLE IF NOT EXISTS products (
    id    INT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100)  NOT NULL,
    type  VARCHAR(50)   NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    stock INT           NOT NULL,
    INDEX idx_products_type (type),
    CONSTRAINT chk_price CHECK (price >= 0),
    CONSTRAINT chk_stock CHECK (stock >= 0)
);
