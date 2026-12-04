INSERT IGNORE INTO orders (id, customer_id, brand, model, category, specs, quantity, price, status, order_date) VALUES
(1, 1, 'HP', 'ProBook 450', 'LAPTOP', '16GB RAM, 512GB SSD, Intel i5', 1, 1200.00, 'DELIVERED', '2026-11-01 10:00:00'),
(2, 1, 'Logitech', 'MX Master 3', 'ACCESSORY', 'Wireless mouse', 2, 90.00, 'DELIVERED', '2026-11-01 10:05:00'),
(3, 1, 'Dell', 'UltraSharp U2723QE', 'ACCESSORY', '27-inch 4K monitor', 1, 550.00, 'PENDING', '2026-11-20 14:30:00'),
(4, 2, 'Lenovo', 'ThinkPad T14', 'LAPTOP', '16GB RAM, 512GB SSD, Ryzen 5', 1, 1100.00, 'SHIPPED', '2026-11-10 09:15:00'),
(5, 2, 'Dell', 'OptiPlex 7010', 'DESKTOP', '8GB RAM, 256GB SSD, Intel i3', 3, 700.00, 'PENDING', '2026-11-22 11:00:00'),
(6, 3, 'Apple', 'MacBook Air M2', 'LAPTOP', '8GB RAM, 256GB SSD', 1, 1400.00, 'DELIVERED', '2026-10-28 16:45:00'),
(7, 3, 'Apple', 'Magic Keyboard', 'ACCESSORY', 'Wireless keyboard', 1, 130.00, 'DELIVERED', '2026-10-28 16:50:00'),
(8, 4, 'Asus', 'ROG Strix G15', 'LAPTOP', '16GB RAM, 1TB SSD, RTX 3060', 1, 1800.00, 'CANCELLED', '2026-11-05 13:20:00'),
(9, 4, 'HP', 'EliteDesk 800', 'DESKTOP', '16GB RAM, 512GB SSD, Intel i7', 2, 900.00, 'SHIPPED', '2026-11-15 10:10:00');