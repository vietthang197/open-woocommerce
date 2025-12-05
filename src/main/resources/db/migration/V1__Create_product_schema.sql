-- Create product schema
CREATE SCHEMA IF NOT EXISTS product;

-- Product Categories table
CREATE TABLE product.product_categories (
    id BIGSERIAL PRIMARY KEY,
    slug VARCHAR(100) UNIQUE NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    parent_id BIGINT REFERENCES product.product_categories(id) ON DELETE CASCADE,
    display_order INTEGER DEFAULT 0,
    product_count INTEGER DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE INDEX idx_product_categories_slug ON product.product_categories(slug);
CREATE INDEX idx_product_categories_parent ON product.product_categories(parent_id);

-- Products table
CREATE TABLE product.products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    short_description TEXT,
    regular_price NUMERIC(10, 2) NOT NULL,
    sale_price NUMERIC(10, 2),
    sku VARCHAR(100) UNIQUE,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    product_type VARCHAR(20) NOT NULL DEFAULT 'SIMPLE',
    stock_quantity INTEGER,
    manage_stock BOOLEAN DEFAULT FALSE,
    in_stock BOOLEAN DEFAULT TRUE,
    featured BOOLEAN DEFAULT FALSE,
    weight NUMERIC(10, 2),
    length NUMERIC(10, 2),
    width NUMERIC(10, 2),
    height NUMERIC(10, 2),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE INDEX idx_products_sku ON product.products(sku);
CREATE INDEX idx_products_status ON product.products(status);
CREATE INDEX idx_products_featured ON product.products(featured);

-- Product Category Mapping table
CREATE TABLE product.product_category_mapping (
    product_id BIGINT NOT NULL REFERENCES product.products(id) ON DELETE CASCADE,
    category_id BIGINT NOT NULL REFERENCES product.product_categories(id) ON DELETE CASCADE,
    PRIMARY KEY (product_id, category_id)
);

CREATE INDEX idx_product_category_mapping_product ON product.product_category_mapping(product_id);
CREATE INDEX idx_product_category_mapping_category ON product.product_category_mapping(category_id);

-- Product Images table
CREATE TABLE product.product_images (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product.products(id) ON DELETE CASCADE,
    url VARCHAR(500) NOT NULL,
    alt VARCHAR(500),
    display_order INTEGER DEFAULT 0
);

CREATE INDEX idx_product_images_product ON product.product_images(product_id);
CREATE INDEX idx_product_images_order ON product.product_images(product_id, display_order);

-- Product Attributes table
CREATE TABLE product.product_attributes (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product.products(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    value VARCHAR(255) NOT NULL,
    is_visible BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_product_attributes_product ON product.product_attributes(product_id);

-- Product Variations table
CREATE TABLE product.product_variations (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product.products(id) ON DELETE CASCADE,
    sku VARCHAR(100),
    price NUMERIC(10, 2) NOT NULL,
    sale_price NUMERIC(10, 2),
    stock_quantity INTEGER,
    in_stock BOOLEAN DEFAULT TRUE,
    variation_data TEXT
);

CREATE INDEX idx_product_variations_product ON product.product_variations(product_id);
CREATE INDEX idx_product_variations_sku ON product.product_variations(sku);

-- Variation Images table
CREATE TABLE product.variation_images (
    id BIGSERIAL PRIMARY KEY,
    variation_id BIGINT NOT NULL REFERENCES product.product_variations(id) ON DELETE CASCADE,
    url VARCHAR(500) NOT NULL,
    alt VARCHAR(500),
    display_order INTEGER DEFAULT 0
);

CREATE INDEX idx_variation_images_variation ON product.variation_images(variation_id);




