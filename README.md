# University Management System

## Project Description and Purpose
The **University Management System** is a comprehensive desktop-based application designed to digitize and streamline the administrative operations of a university. It provides an efficient interface for managing student and faculty details, handling examinations, processing fees, and tracking attendance/leaves.

The system aims to replace manual paperwork with a centralized database-driven solution, ensuring data accuracy and quick access to information for administrators.

## Features
- **User Authentication**: Secure login for administrators.
- **Student & Faculty Management**: Add, update, and view details of students and faculty members.
- **Examination Management**: Enter marks and view examination results.
- **Fee Management**: Manage fee structures and process student fee payments.
- **Attendance & Leave**: Apply for and track leaves for both students and faculty.
- **Utility Tools**: Built-in access to Calculator and Notepad.
- **Responsive UI**: User-friendly interface built with Java Swing.

## Tech Stack
- **Language**: Java 17 (Core Java)
- **GUI Framework**: Java Swing (AWT/Swing)
- **Database**: MySQL 8.0
- **Database Connector**: mysql-connector-java-8.0.28.jar
- **Utilities**: rs2xml.jar (for table handling), jcalendar-tz-1.3.3-4.jar (for date picking)
- **IDE**: NetBeans (Recommended) / any Java IDE

## Database Schema
The application requires a MySQL database named `universitymanagementsystem` with the following tables:

1.  **login**: `username` (varchar), `password` (varchar)
2.  **student**: `name`, `fname`, `rollno`, `dob`, `address`, `phone`, `email`, `class_x`, `class_xii`, `aadhar`, `course`, `branch`
3.  **teacher**: `name`, `fname`, `empID`, `dob`, `address`, `phone`, `email`, `class_x`, `class_xii`, `aadhar`, `course`, `branch`
4.  **subject**: `rollno`, `semester`, `subject1`, `subject2`, `subject3`, `subject4`, `subject5`
5.  **marks**: `rollno`, `semester`, `marks1`, `marks2`, `marks3`, `marks4`, `marks5`
6.  **collegefee**: `rollno`, `course`, `branch`, `semester`, `fee_paid`
7.  **studentleave**: `rollno`, `date`, `duration`
8.  **teacherleave**: `empID`, `date`, `duration`

## Setup and Installation Instructions

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- MySQL Server (8.0 recommended)
- NetBeans IDE (optional but recommended)

### Step 1: Database Setup
1.  Open your MySQL Command Line Client or Workbench.
2.  Create the database:
    ```sql
    CREATE DATABASE universitymanagementsystem;
    USE universitymanagementsystem;
    ```
3.  Create the required tables (You can run these commands or import a provided SQL file if available):
    ```sql
    create table login(username varchar(50), password varchar(50));
    insert into login values('admin', '12345');

    -- Create other tables as per the schema description above
    -- Example for student table:
    create table student(name varchar(20), fname varchar(20), rollno varchar(20), dob varchar(20), address varchar(100), phone varchar(20), email varchar(25), class_x varchar(20), class_xii varchar(20), aadhar varchar(20), course varchar(20), branch varchar(20));
    -- Repeat for teacher, subject, marks, collegefee, studentleave, teacherleave
    ```

### Step 2: Project Configuration
1.  Clone or download the project source code.
2.  Open the project in NetBeans (or your preferred IDE).
3.  Ensure the following JAR files are added to the project's **Libraries** / **Classpath**:
    - `mysql-connector-java-8.0.28.jar`
    - `rs2xml.jar`
    - `jcalendar-tz-1.3.3-4.jar`
4.  Open `src/university/management/system/Conn.java` and update the database credentials if your MySQL password is not `root`:
    ```java
    c = DriverManager.getConnection("jdbc:mysql:///universitymanagementsystem", "root", "YOUR_PASSWORD");
    ```

### Step 3: Running the Application
**Via IDE:**
- Right-click on `Splash.java` or `Project.java` and select **Run File**.

**Via Command Line:**
Navigate to the compiled classes directory (e.g., `build/classes`) and run:
```bash
java -cp ".;path/to/mysql-connector.jar;path/to/rs2xml.jar;path/to/jcalendar.jar" university.management.system.Splash
```

## Screenshots

### Overview
| Login Screen | Dashboard |
|:---:|:---:|
| ![Login](ui%20ss/adminlogin.bmp) | ![Dashboard](ui%20ss/ui.bmp) |

### Student Management
| Student Registration | Student Details | Update Details |
|:---:|:---:|:---:|
| ![Registration](ui%20ss/student%20registration.bmp) | ![Details](ui%20ss/student%20details.bmp) | ![Update](ui%20ss/update%20student%20details.bmp) |

### Faculty Management
| Teacher Registration | Faculty Details | Update Details |
|:---:|:---:|:---:|
| ![Registration](ui%20ss/teacher%20registration.bmp) | ![Details](ui%20ss/faculty%20details.bmp) | ![Update](ui%20ss/update%20faculty%20details.bmp) |

### Academic & Fees
| Enter Marks | Examination Results | Fee Structure |
|:---:|:---:|:---:|
| ![Enter Marks](ui%20ss/enter%20marks.bmp) | ![Result](ui%20ss/result.bmp) | ![Fee Structure](ui%20ss/fee%20structure.bmp) |

### Leave Management
| Apply Student Leave | Apply Teacher Leave | Student Leave Details |
|:---:|:---:|:---:|
| ![Student Leave](ui%20ss/apply%20student%20leave.bmp) | ![Teacher Leave](ui%20ss/apply%20teacher%20leave.bmp) | ![Leave Details](ui%20ss/student%20leave%20details.bmp) |
