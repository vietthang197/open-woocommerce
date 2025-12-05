-- Create customer schema and tables
CREATE SCHEMA IF NOT EXISTS customer;

CREATE TABLE customer.customers (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    phone VARCHAR(30),
    last_login_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE INDEX idx_customers_email ON customer.customers(email);

CREATE TABLE customer.addresses (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customer.customers(id) ON DELETE CASCADE,
    address_type VARCHAR(20),
    line1 VARCHAR(255),
    line2 VARCHAR(255),
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100),
    postalCode VARCHAR(20)
);

CREATE INDEX idx_addresses_customer ON customer.addresses(customer_id);

CREATE TABLE customer.customer_notes (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customer.customers(id) ON DELETE CASCADE,
    note TEXT,
    created_by VARCHAR(100),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_customer_notes_customer ON customer.customer_notes(customer_id);





