-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS student_registry;

-- Step 2: Use the database
USE student_registry;

-- Step 3: Create the student_records table
CREATE TABLE IF NOT EXISTS student_records (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email_address VARCHAR(180) UNIQUE NOT NULL,
    student_age INT NOT NULL CHECK (student_age BETWEEN 16 AND 65),
    department VARCHAR(120) NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Step 4: Insert sample data (optional)
INSERT IGNORE INTO student_records (full_name, email_address, student_age, department) VALUES
('Michael Johnson', 'michael.johnson@university.edu', 21, 'Information Technology'),
('Sarah Williams', 'sarah.williams@university.edu', 20, 'Business Administration'),
('David Chen', 'david.chen@university.edu', 22, 'Mechanical Engineering'),
('Emily Davis', 'emily.davis@university.edu', 19, 'Biology'),
('James Rodriguez', 'james.rodriguez@university.edu', 23, 'Computer Engineering'),
('Lisa Thompson', 'lisa.thompson@university.edu', 21, 'Psychology'),
('Robert Kim', 'robert.kim@university.edu', 20, 'Economics');

-- Step 5: Verify the setup
SELECT * FROM student_records;
DESCRIBE student_records;