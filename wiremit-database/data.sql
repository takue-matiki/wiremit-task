

-- SAMPLE DATA


-- CUSTOMERS
INSERT INTO customers (id, full_name, email)
VALUES
    (1, 'John Moyo', 'john@example.com'),
    (2, 'Sarah Dube', 'sarah@example.com'),
    (3, 'Peter Ndlovu', 'peter@example.com');


-- RECIPIENTS
INSERT INTO recipients
(id, customer_id, full_name, account_number, bank_name)
VALUES
    (1, 1, 'Mary Moyo', '1000012345', 'CBZ Bank'),
    (2, 1, 'David Moyo', '1000012346', 'Stanbic Bank'),
    (3, 2, 'Grace Dube', '2000012345', 'FBC Bank'),
    (4, 3, 'James Ndlovu', '3000012345', 'NMB Bank');


-- TRANSFERS
INSERT INTO transfers
(id, customer_id, recipient_id, amount, fee, total, status, created_at)
VALUES

-- Customer 1 transfers
(1, 1, 1, 50.00, 2.00, 52.00,
 'PENDING', CURRENT_TIMESTAMP - INTERVAL '2 hours'),

(2, 1, 2, 100.00, 3.00, 103.00,
 'PAID', CURRENT_TIMESTAMP - INTERVAL '3 days'),

(3, 1, 1, 200.00, 6.00, 206.00,
 'FAILED', CURRENT_TIMESTAMP - INTERVAL '5 days'),

(4, 1, 2, 10.00, 2.00, 12.00,
 'CANCELLED', CURRENT_TIMESTAMP - INTERVAL '10 days'),

(5, 1, 1, 500.00, 15.00, 515.00,
 'PENDING', CURRENT_TIMESTAMP - INTERVAL '30 minutes'),

(6, 1, 2, 1000.00, 30.00, 1030.00,
 'PAID', CURRENT_TIMESTAMP - INTERVAL '40 days'),


-- Customer 2 transfers
(7, 2, 3, 75.00, 2.25, 77.25,
 'PENDING', CURRENT_TIMESTAMP - INTERVAL '3 hours'),

(8, 2, 3, 150.00, 4.50, 154.50,
 'PAID', CURRENT_TIMESTAMP - INTERVAL '6 days'),

(9, 2, 3, 300.00, 9.00, 309.00,
 'FAILED', CURRENT_TIMESTAMP - INTERVAL '45 days'),

(10, 2, 3, 50.00, 2.00, 52.00,
 'CANCELLED', CURRENT_TIMESTAMP - INTERVAL '15 days');


-- Reset identity sequences after inserting explicit IDs
SELECT setval(
               pg_get_serial_sequence('customers', 'id'),
               (SELECT MAX(id) FROM customers)
       );

SELECT setval(
               pg_get_serial_sequence('recipients', 'id'),
               (SELECT MAX(id) FROM recipients)
       );

SELECT setval(
               pg_get_serial_sequence('transfers', 'id'),
               (SELECT MAX(id) FROM transfers)
       );
