# Campus Resource Booking System

A Java Servlet & JSP web application for booking campus resources (seminar halls, labs, classrooms, and equipment) with an Admin approval workflow.

## Setup Instructions
1. **Database:** Import `sql/schema.sql` into MySQL (`campus_booking` database).
2. **DB Config:** Update your MySQL username/password in `src/main/java/com/campus/dao/DBConnection.java`.
3. **Run:** Deploy on **Apache Tomcat 10.1+** with context path `/CampusBooking` and open `http://localhost:8080/CampusBooking`.

## Default Login Credentials
*(Created automatically when you import `sql/schema.sql`)*

| Role | Email | Password |
| :--- | :--- | :--- |
| **Admin** | `admin@college.edu` | `admin123` |
| **Student** | `student@college.edu` | `student123` |

New students can also register directly from the **Register here** link on the login page.