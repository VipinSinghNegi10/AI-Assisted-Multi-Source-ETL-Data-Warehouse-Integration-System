
-- etl_project sql file

-- create database
create database etl_project;

-- use database
use etl_project;

-- create table 1
CREATE TABLE users_cleaned (

    id INT PRIMARY KEY,

    name VARCHAR(100),

    email VARCHAR(255),

    phone VARCHAR(50),

    salary DOUBLE,

    updated_at DATE
);

-- table 2
CREATE TABLE etl_log (

    id INT AUTO_INCREMENT PRIMARY KEY,

    start_time TIMESTAMP,

    end_time TIMESTAMP,

    rows_processed INT,

    success_count INT,

    failure_count INT,

    execution_time_ms BIGINT
);

-- table 3
CREATE TABLE source_orders (

    order_id INT PRIMARY KEY,

    user_id INT,

    item_id INT,

    item_name VARCHAR(100),

    category VARCHAR(100),

    amount DECIMAL(10,2),

    updated_at TIMESTAMP
);


-- table 4
CREATE TABLE etl_sync_tracker (

    id INT PRIMARY KEY,

    last_sync_time TIMESTAMP
);


-- table 5
CREATE TABLE dim_user (

    user_key INT PRIMARY KEY,

    user_name VARCHAR(100),

    email VARCHAR(255),

    phone VARCHAR(50)
);

-- table 6
CREATE TABLE dim_item (

    item_key INT PRIMARY KEY,

    item_name VARCHAR(100),

    category VARCHAR(100)
);

-- table 7
CREATE TABLE dim_date (

    date_key DATE PRIMARY KEY,

    year INT,

    month INT,

    day INT
);
	
-- table 8
CREATE TABLE fact_order (

    order_id INT PRIMARY KEY,

    user_key INT,

    item_key INT,

    amount DECIMAL(10,2),

    date_key DATE,

    FOREIGN KEY (user_key)
    REFERENCES dim_user(user_key),

    FOREIGN KEY (item_key)
    REFERENCES dim_item(item_key),

    FOREIGN KEY (date_key)
    REFERENCES dim_date(date_key)
);

-- table 9
CREATE TABLE etl_error_log (

    id INT AUTO_INCREMENT PRIMARY KEY,

    pipeline_name VARCHAR(100),

    source_count INT,

    target_count INT,

    error_message VARCHAR(255),

    created_at TIMESTAMP
    DEFAULT CURRENT_TIMESTAMP
);

-- table 10
CREATE TABLE ai_recommendations (

                                    id INT AUTO_INCREMENT PRIMARY KEY,

                                    recommendation LONGTEXT,

                                    accuracy_score DOUBLE,

                                    created_at TIMESTAMP
                                        DEFAULT CURRENT_TIMESTAMP

);

-- indexing
CREATE INDEX idx_user_key
ON fact_order(user_key);

CREATE INDEX idx_item_key
ON fact_order(item_key);

CREATE INDEX idx_date_key
ON fact_order(date_key);


-- insert data
INSERT INTO source_orders
VALUES
(1,101,1,'Laptop','Electronics',1200,'2026-01-10 10:00:00'),

(2,102,2,'Shoes','Fashion',300,'2026-01-15 12:00:00'),

(3,103,1,'Laptop','Electronics',1500,'2026-02-03 14:00:00'),

(4,101,3,'Keyboard','Electronics',200,'2026-02-10 16:00:00'),

(5,102,1,'Laptop','Electronics',1000,'2026-03-01 09:00:00'),

(6,103,2,'Shoes','Fashion',400,'2026-03-20 11:00:00');


-- queries
SELECT * FROM users_cleaned;

SELECT * FROM etl_log;

SELECT * FROM dim_user;

SELECT * FROM dim_item;

SELECT * FROM dim_date;

SELECT * FROM fact_order;

SELECT * FROM etl_error_log;

-- update
UPDATE etl_sync_tracker
SET last_sync_time =
'2000-01-01 00:00:00'
WHERE id = 1;