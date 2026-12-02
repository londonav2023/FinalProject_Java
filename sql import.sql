CREATE DATABASE sql11665897;
CREATE USER 'sql11665897'@'localhost' IDENTIFIED BY 'YourPassword';
GRANT ALL PRIVILEGES ON sql11665897.* TO 'sql11665897'@'localhost';
USE sql11665897;

CREATE TABLE Users (id INT PRIMARY KEY, username VARCHAR(50), password VARCHAR(50));
INSERT INTO Users VALUES (1,'locked_out_user','secret_sauce'),
                         (2,'problem_user','secret_sauce'),
                         (3,'standard_user','secret_sauce');   -- test02 uses id=3

CREATE TABLE Products (id INT AUTO_INCREMENT PRIMARY KEY,
                       product_name VARCHAR(50), price DECIMAL(5,1));
INSERT INTO Products (product_name, price) VALUES
 ('teami',5.5),('pesek_zman',4.9),('mekupelet',6.9),   -- sum = 17.3 (test05)
 ('bamba',3.0),('bisli',3.5),('krembo',2.0),('shoko',4.0),('click',5.0); -- 8 rows (test03)