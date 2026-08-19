INSERT INTO orders (order_code, customer_id, customer_name, customer_phone, delivery_address, status, current_lat, current_lng)
VALUES
    ('ORD-1001', 'CUST-1001', 'Asha Patil', '+91-9000000001', '221B Baker Street, Pune', 'CREATED', 18.5204, 73.8567),
    ('ORD-1002', 'CUST-1002', 'Rohan Mehta', '+91-9000000002', '12 MG Road, Bengaluru', 'OUT_FOR_DELIVERY', 12.9716, 77.5946);

INSERT INTO order_status_history (order_id, status, note)
SELECT id, status, 'Initial seed status' FROM orders;
