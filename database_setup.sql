-- ============================================
-- CYBER HEIST SIMULATOR - DATABASE SETUP
-- ============================================

-- Buat database baru
CREATE DATABASE IF NOT EXISTS cyber_heist_db;
USE cyber_heist_db;

-- Tabel untuk menyimpan target bank
CREATE TABLE bank_targets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    bank_name VARCHAR(100) NOT NULL,
    location VARCHAR(100) NOT NULL,
    security_level ENUM('Low', 'Medium', 'High', 'Maximum') NOT NULL,
    funds DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert data target bank
INSERT INTO bank_targets (bank_name, location, security_level, funds) VALUES
('Swiss National Bank', 'Zurich, Switzerland', 'Maximum', 8500.00),
('Bank of America', 'New York, USA', 'High', 7200.00),
('Deutsche Bank', 'Frankfurt, Germany', 'High', 6800.00),
('HSBC Holdings', 'London, UK', 'High', 6500.00),
('JPMorgan Chase', 'New York, USA', 'High', 6200.00),
('Mitsubishi UFJ', 'Tokyo, Japan', 'Medium', 5500.00),
('Bank of China', 'Beijing, China', 'Medium', 5200.00),
('Royal Bank of Canada', 'Toronto, Canada', 'Medium', 4800.00),
('Santander Bank', 'Madrid, Spain', 'Medium', 4200.00),
('Commonwealth Bank', 'Sydney, Australia', 'Low', 3500.00);

-- Tabel untuk log aktivitas hacker (opsional)
CREATE TABLE hack_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    hacker_name VARCHAR(50),
    target_id INT,
    action VARCHAR(100),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (target_id) REFERENCES bank_targets(id)
);

-- View untuk melihat target berdasarkan security level
CREATE VIEW high_value_targets AS
SELECT * FROM bank_targets 
WHERE security_level IN ('High', 'Maximum') 
ORDER BY funds DESC;

-- View untuk statistik
CREATE VIEW target_statistics AS
SELECT 
    security_level,
    COUNT(*) as total_targets,
    SUM(funds) as total_funds,
    AVG(funds) as avg_funds
FROM bank_targets
GROUP BY security_level;

-- ============================================
-- Query untuk testing
-- ============================================

-- Lihat semua target
SELECT * FROM bank_targets ORDER BY funds DESC;

-- Lihat target berdasarkan security level
SELECT * FROM bank_targets WHERE security_level = 'High';

-- Lihat statistik
SELECT * FROM target_statistics;

-- Update status target (simulasi setelah diretas)
-- UPDATE bank_targets SET status = 'BREACHED' WHERE id = 1;