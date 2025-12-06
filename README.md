#Student-Management-with-Spring-JSPs
Overview

A simple Student Management System built with Spring Boot, Spring MVC, JPA (Hibernate), MySQL, MapStruct, and JSP — allowing you to create, read, update, and delete student records via web pages (not JSON REST).
The app uses DTO → Entity mapping for clean separation, and renders UI using JSP + Bootstrap.

Features

Add new student (first name, last name, email, mobile).

List all students in a table view.

Edit existing student details.

Delete a student.

DTO ↔ Entity mapping using MapStruct.

JSP-based UI (not REST API) for full MVC experience.

MySQL persistence with Spring Data JPA.

Technologies & Libraries

Java 17

Spring Boot 4

Spring MVC + JSP

Spring Data JPA + Hibernate

MySQL (Connector/J)

MapStruct (for DTO ⇄ Entity mapping)

JSTL for JSP pages

Bootstrap (UI styling)

Maven (build tool)

Project Structure
student-management-with-spring-jsps/
 ├─ src/main/java/…           → Entities, DTOs, Repositories, Services, Controllers, Mappers  
 ├─ src/main/webapp/WEB-INF/views/  → JSP pages (students.jsp, add-student.jsp, edit-student.jsp)  
 ├─ pom.xml                    → Maven build + dependencies  
 └─ application.properties     → DB + view configuration  

Setup & Run Locally

Clone the repository

git clone https://github.com/your-username/student-management-with-spring-jsps.git
cd student-management-with-spring-jsps


Configure database

Ensure MySQL is installed and running.

Create a database, e.g. student_management_db.

Update database credentials in src/main/resources/application.properties (URL, username, password).

Build and run

mvn clean install
mvn spring-boot:run


or run the generated JAR:

java -jar target/student-management-with-spring-jsps-0.0.1-SNAPSHOT.jar


Open in browser
Visit: http://localhost:8080/students

To add a student: http://localhost:8080/students/add

To edit / delete: links provided in list page

Configuration

In application.properties, these properties are essential for JSP + MySQL:

spring.datasource.url=jdbc:mysql://localhost:3306/student_management_db
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp


Also ensure JSP dependencies are present in pom.xml:

tomcat-embed-jasper (for JSP rendering)

JSTL libraries

Usage Flow

Open /students → shows list of students.

Click Add Student → fill form → submit → redirected back to list (the new student appears).

Click Edit beside a student → update details → submit → redirected to list with updated info.

Click Delete to remove a student from database.
