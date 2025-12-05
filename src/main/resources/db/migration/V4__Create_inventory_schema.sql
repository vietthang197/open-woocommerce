-- Create inventory schema and tables
CREATE SCHEMA IF NOT EXISTS inventory;

CREATE TABLE inventory.inventory_stock (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT UNIQUE NOT NULL,
    quantity INTEGER NOT NULL DEFAULT 0,
    low_stock_threshold INTEGER DEFAULT 5,
    updated_at TIMESTAMP
);

CREATE INDEX idx_inventory_stock_product ON inventory.inventory_stock(product_id);

CREATE TABLE inventory.inventory_adjustments (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL,
    delta INTEGER NOT NULL,
    reason VARCHAR(100),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_inventory_adjustments_product ON inventory.inventory_adjustments(product_id);





