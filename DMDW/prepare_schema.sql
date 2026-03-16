-- Generate more data in the OLTP 'sales' table if not already populated
DO $$ 
BEGIN
    IF (SELECT COUNT(*) FROM sales) < 100000 THEN
        INSERT INTO sales (sale_datetime, customer_id, product_id, location_id, quantity, unit_price_at_sale, discount_amount, tax_amount)
        SELECT
            timestamp '2026-03-01 00:00:00' + random() * (timestamp '2026-03-31 23:59:59' - timestamp '2026-03-01 00:00:00'),
            (random() * 1 + 1)::int, 
            (random() * 1 + 1)::int,
            (random() * 1 + 1)::int,
            (random() * 10 + 1)::int,
            1250.00,
            0,
            0
        FROM generate_series(1, 1000000);
    END IF;
END $$;

-- Create Dimensional Tables
CREATE TABLE IF NOT EXISTS dim_date (
    date_id INT PRIMARY KEY,
    full_date DATE NOT NULL,
    year INT NOT NULL,
    month INT NOT NULL,
    day INT NOT NULL
);

INSERT INTO dim_date (date_id, full_date, year, month, day)
SELECT 
    to_char(d, 'YYYYMMDD')::INT,
    d,
    EXTRACT(YEAR FROM d),
    EXTRACT(MONTH FROM d),
    EXTRACT(DAY FROM d)
FROM generate_series('2025-01-01'::date, '2030-12-31'::date, '1 day'::interval) d
ON CONFLICT (date_id) DO NOTHING;

CREATE TABLE IF NOT EXISTS dim_product (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(200),
    sku VARCHAR(80),
    category VARCHAR(100)
);

INSERT INTO dim_product (product_id, product_name, sku, category)
SELECT id, product_name, sku, category FROM product
ON CONFLICT (product_id) DO NOTHING;

CREATE TABLE IF NOT EXISTS dim_location (
    location_id INT PRIMARY KEY,
    location_name VARCHAR(200),
    city VARCHAR(100),
    country VARCHAR(100)
);

INSERT INTO dim_location (location_id, location_name, city, country)
SELECT id, location_name, city, country FROM location
ON CONFLICT (location_id) DO NOTHING;

-- Create Fact Table
CREATE TABLE IF NOT EXISTS fact_sales (
    sale_id BIGSERIAL PRIMARY KEY,
    date_id INT REFERENCES dim_date(date_id),
    product_id INT REFERENCES dim_product(product_id),
    location_id INT REFERENCES dim_location(location_id),
    quantity INT,
    total_amount NUMERIC(12,2)
);

TRUNCATE TABLE fact_sales;

-- Migrate data from OLTP sales table to Dimensional fact_sales
INSERT INTO fact_sales (date_id, product_id, location_id, quantity, total_amount)
SELECT 
    to_char(sale_datetime, 'YYYYMMDD')::INT,
    product_id,
    location_id,
    quantity,
    quantity * unit_price_at_sale
FROM sales;
