CREATE DATABASE IF NOT EXISTS crime_management;
USE crime_management;

-- Officers Table
CREATE TABLE IF NOT EXISTS officers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    rank_title VARCHAR(50),
    assigned_cases INT DEFAULT 0,
    solved_cases INT DEFAULT 0,
    performance_score DOUBLE DEFAULT 0.0
);

-- Cases Table
CREATE TABLE IF NOT EXISTS cases (
    id INT AUTO_INCREMENT PRIMARY KEY,
    crime_type VARCHAR(50) NOT NULL,
    location VARCHAR(100),
    date_reported DATE,
    status VARCHAR(20) DEFAULT 'OPEN',
    priority INT DEFAULT 1,
    assigned_officer_id INT,
    description TEXT,
    FOREIGN KEY (assigned_officer_id) REFERENCES officers(id)
);

-- Public Reports Table
CREATE TABLE IF NOT EXISTS public_reports (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    location VARCHAR(100),
    description TEXT,
    date_submitted DATE,
    status VARCHAR(20) DEFAULT 'PENDING'
);

-- Criminal Records Table
CREATE TABLE IF NOT EXISTS criminal_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    crime_history TEXT,
    associated_case_id INT,
    FOREIGN KEY (associated_case_id) REFERENCES cases(id)
);

-- Criminal Connections (For Graph Algorithm matching relationships)
CREATE TABLE IF NOT EXISTS criminal_connections (
    criminal_a_id INT,
    criminal_b_id INT,
    FOREIGN KEY (criminal_a_id) REFERENCES criminal_records(id),
    FOREIGN KEY (criminal_b_id) REFERENCES criminal_records(id),
    PRIMARY KEY (criminal_a_id, criminal_b_id)
);

-- Insert Sample Data
INSERT INTO officers (name, rank_title, assigned_cases, solved_cases, performance_score) VALUES 
('John Doe', 'Inspector', 1, 5, 8.5),
('Jane Smith', 'Sergeant', 0, 2, 7.0),
('Mike Johnson', 'Captain', 0, 10, 9.2);

INSERT INTO cases (crime_type, location, date_reported, status, priority, assigned_officer_id, description) VALUES 
('Robbery', 'Downtown', '2023-10-01', 'OPEN', 5, 1, 'Bank robbery at 1st ave'),
('Vandalism', 'Central Park', '2023-10-02', 'CLOSED', 2, 2, 'Graffiti on the statue'),
('Fraud', 'Wall St', '2023-10-03', 'OPEN', 4, NULL, 'Wire fraud investigation');

INSERT INTO public_reports (name, location, description, date_submitted, status) VALUES 
('Alice', 'Brooklyn', 'Suspicious activity near the warehouse', '2023-10-04', 'PENDING');

INSERT INTO criminal_records (name, crime_history, associated_case_id) VALUES 
('Tom Hacker', 'Cyber Crimes', 3),
('Burglar Bill', 'Multiple B&E', 1);

INSERT INTO criminal_connections (criminal_a_id, criminal_b_id) VALUES 
(1, 2);

