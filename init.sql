CREATE DATABASE IF NOT EXISTS bookdb DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bookdb;

CREATE TABLE IF NOT EXISTS borrow_record (
                                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             book_name VARCHAR(100) NOT NULL,
    borrower VARCHAR(50) NOT NULL,
    borrow_date DATETIME,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO borrow_record (book_name, borrower, borrow_date) VALUES ('Java编程思想', '张三', NOW());
INSERT INTO borrow_record (book_name, borrower, borrow_date) VALUES ('MySQL必知必会', '李四', NOW());