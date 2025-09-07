# Student Registry System

A Java console application for managing university student records with MySQL database integration.

## 📋 Prerequisites

- *Java 8 or later* installed
- *MySQL Server* installed and running
- *MySQL Workbench* (recommended for database setup)

## 🚀 Quick Setup (5 minutes)

### Step 1: Download MySQL Connector

1. Go to [MySQL Connector/J Downloads](https://dev.mysql.com/downloads/connector/j/)
2. Download the latest version (e.g., mysql-connector-j-8.2.0.jar)
3. Save it in your project root folder (not in src folder)

### Step 2: Database Setup

1. Open *MySQL Workbench*
2. Connect to your MySQL server
3. Copy and paste the SQL commands from registry_database_setup.sql
4. Run all commands
5. Verify the student_registry database and student_records table are created

### Step 3: Configure Java Connection

1. Open src/DBConnector.java
2. Update only this line with your MySQL password:
   java
   private static final String DB_PASSWORD = "your_mysql_password";

3. Save the file

### Step 4: Compile and Run

*Windows:*
cmd
javac -cp "mysql-connector-j-8.2.0.jar;." src/*.java
java -cp "mysql-connector-j-8.2.0.jar;src;." StudentRegistryApp


*Linux/Mac:*
bash
javac -cp "mysql-connector-j-8.2.0.jar:." src/*.java
java -cp "mysql-connector-j-8.2.0.jar:src:." StudentRegistryApp


## 📁 Project Structure


StudentRegistrySystem/
├── .gitignore
├── README.md
├── registry_database_setup.sql
├── mysql-connector-j-8.2.0.jar   # MySQL JDBC driver (download separately)
└── src/
├── StudentRecord.java              # Data model
├── DBConnector.java               # Database connection
├── StudentService.java            # Database operations
└── StudentRegistryApp.java        # Main application


## 🎯 Features

- ✅ Register new students
- ✅ Display all students
- ✅ Search student by ID
- ✅ Modify student records
- ✅ Remove student records
- ✅ Search students by name
- ✅ Advanced input validation
- ✅ Comprehensive error handling

## 📝 How to Use

1. *Run the application*
2. *Choose from menu options:*
    - 1 - Register new student
    - 2 - Display all students
    - 3 - Search student by ID
    - 4 - Modify student record
    - 5 - Remove student record
    - 6 - Search by name
    - 7 - Exit application

## 🛠 Default MySQL Connection Settings

- *Host:* localhost
- *Port:* 3306
- *Database:* student_registry
- *Username:* root
- *Password:* (set in src/DBConnector.java)

## ❓ Troubleshooting

### "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
- *Solution:* Make sure the MySQL connector JAR file is in your project root folder and included in the classpath

### "Access denied for user 'root'@'localhost'"
- *Solution:* Check your MySQL password in src/DBConnector.java

### "Unknown database 'student_registry'"
- *Solution:* Run the SQL setup commands in MySQL Workbench first

### "Communications link failure"
- *Solution:* Make sure MySQL server is running

### Compilation errors on Windows
- *Solution:* Use double quotes around the classpath: "mysql-connector-j-8.2.0.jar;."

## 🔧 Database Schema

sql
CREATE TABLE student_records (
student_id INT AUTO_INCREMENT PRIMARY KEY,
full_name VARCHAR(120) NOT NULL,
email_address VARCHAR(180) UNIQUE NOT NULL,
student_age INT NOT NULL,
department VARCHAR(120) NOT NULL
);


## 📊 Sample Data

The setup includes 7 sample students from various departments:
- Michael Johnson (Information Technology)
- Sarah Williams (Business Administration)
- David Chen (Mechanical Engineering)
- Emily Davis (Biology)
- James Rodriguez (Computer Engineering)
- Lisa Thompson (Psychology)
- Robert Kim (Economics)

## 🚨 Important Notes

1. *Change the default password* in src/DBConnector.java
2. *MySQL server must be running* before starting the application
3. *Use the exact JAR filename* in compile/run commands
4. *Database and table are created automatically* on first run

## 📱 Example Usage


=== Welcome to Student Registry System ===

=== Student Registry Menu ===
1. Register New Student
2. Display All Students
3. Search Student by ID
4. Modify Student Record
5. Remove Student Record
6. Search Students by Name
7. Exit Application

Please select an option: 1

=== Register New Student ===
Enter full name: Alex Martinez
Enter email address: alex.martinez@university.edu
Enter age: 21
Enter department: Computer Science
Student registered successfully!


## 🎉 That's It!

Your Student Registry System is ready to use. The application will automatically:
- Create the database table if it doesn't exist
- Validate all input data with enhanced rules
- Handle database errors gracefully
- Provide a user-friendly console interface

*Need help?* Check the troubleshooting section above or verify your MySQL connection settings.