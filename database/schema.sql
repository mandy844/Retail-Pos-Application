CREATE DATABASE retail_pos;
\connect retail_pos;

CREATE TABLE categories (
 category_id SERIAL PRIMARY KEY,
 category_name VARCHAR(80) NOT NULL UNIQUE
);
CREATE TABLE products (
 product_id SERIAL PRIMARY KEY,
 product_name VARCHAR(120) NOT NULL,
 description VARCHAR(255),
 category_id INTEGER REFERENCES categories(category_id) ON UPDATE CASCADE ON DELETE SET NULL,
 price NUMERIC(12,2) NOT NULL CHECK(price >= 0),
 quantity INTEGER NOT NULL DEFAULT 0 CHECK(quantity >= 0),
 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE sales (
 sale_id BIGSERIAL PRIMARY KEY,
 sale_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 total_amount NUMERIC(12,2) NOT NULL CHECK(total_amount >= 0)
);
CREATE TABLE sale_items (
 sale_item_id BIGSERIAL PRIMARY KEY,
 sale_id BIGINT NOT NULL REFERENCES sales(sale_id) ON DELETE CASCADE,
 product_id INTEGER NOT NULL REFERENCES products(product_id),
 quantity INTEGER NOT NULL CHECK(quantity > 0),
 unit_price NUMERIC(12,2) NOT NULL CHECK(unit_price >= 0),
 subtotal NUMERIC(12,2) NOT NULL CHECK(subtotal >= 0)
);
CREATE TABLE payments (
 payment_id BIGSERIAL PRIMARY KEY,
 sale_id BIGINT NOT NULL UNIQUE REFERENCES sales(sale_id) ON DELETE CASCADE,
 payment_method VARCHAR(20) NOT NULL CHECK(payment_method IN ('CASH','CARD','MOBILE_MONEY')),
 amount_paid NUMERIC(12,2) NOT NULL CHECK(amount_paid >= 0),
 payment_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 reference_number VARCHAR(100)
);
CREATE INDEX idx_products_name ON products(LOWER(product_name));
CREATE INDEX idx_sales_date ON sales(sale_date DESC);
CREATE INDEX idx_sale_items_sale ON sale_items(sale_id);
INSERT INTO categories(category_name) VALUES
('Food & Beverages'),('Household'),('Personal Care'),('Stationery')
ON CONFLICT(category_name) DO NOTHING;
INSERT INTO products(product_name,description,category_id,price,quantity)
SELECT 'Bottled water','500ml bottled drinking water',category_id,60.00,40
FROM categories WHERE category_name='Food & Beverages';
