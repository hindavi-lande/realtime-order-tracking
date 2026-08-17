CREATE TABLE orders (
    id              BIGSERIAL PRIMARY KEY,
    order_code      VARCHAR(20)     NOT NULL UNIQUE,
    customer_name   VARCHAR(100)    NOT NULL,
    customer_phone  VARCHAR(20)     NOT NULL,
    delivery_address VARCHAR(255)   NOT NULL,
    status          VARCHAR(30)     NOT NULL DEFAULT 'CREATED',
    current_lat     DOUBLE PRECISION,
    current_lng     DOUBLE PRECISION,
    created_at      TIMESTAMP       NOT NULL DEFAULT now(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT now()
);

CREATE INDEX idx_orders_status ON orders (status);
CREATE INDEX idx_orders_order_code ON orders (order_code);
