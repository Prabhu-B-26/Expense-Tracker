CREATE TABLE IF NOT EXISTS expenses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    amount DOUBLE,
    category VARCHAR(255),
    date VARCHAR(255)
);

