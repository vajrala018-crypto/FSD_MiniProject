CREATE DATABASE IF NOT EXISTS campus_booking;
USE campus_booking;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  roll_no VARCHAR(30),
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role ENUM('USER','ADMIN') NOT NULL DEFAULT 'USER'
);

CREATE TABLE resources (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  type VARCHAR(50) NOT NULL,
  capacity INT NOT NULL,
  location VARCHAR(100)
);

CREATE TABLE bookings (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  resource_id INT NOT NULL,
  booking_date DATE NOT NULL,
  start_time TIME NOT NULL,
  end_time TIME NOT NULL,
  purpose VARCHAR(255),
  status VARCHAR(15) NOT NULL DEFAULT 'PENDING',
  FOREIGN KEY (user_id) REFERENCES users(id),
  FOREIGN KEY (resource_id) REFERENCES resources(id)
);

INSERT INTO users (name, roll_no, email, password, role) VALUES
 ('Admin', NULL, 'admin@college.edu', 'admin123', 'ADMIN'),
 ('Surendra', '20761A0501', 'student@college.edu', 'student123', 'USER');

INSERT INTO resources (name, type, capacity, location) VALUES
 ('Seminar Hall 1', 'Seminar Hall', 200, 'Main Block'),
 ('CSE Lab 2', 'Lab', 60, 'CSE Block'),
 ('Smart Classroom', 'Classroom', 80, 'Academic Block'),
 ('Projector Set A', 'Equipment', 1, 'Store Room');
