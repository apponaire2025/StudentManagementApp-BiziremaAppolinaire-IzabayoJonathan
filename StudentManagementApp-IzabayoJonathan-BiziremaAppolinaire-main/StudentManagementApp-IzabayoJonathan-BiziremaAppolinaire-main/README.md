Student Management System
---------------------------

Java Swing CRUD Application using JDBC and OOP

 Group Members
 ---------------

Izabayo Jonathan — 24RP11334

Bizirema Appolinaire — 24RP07309

Project Objective
-------------------

Create a Java Swing desktop CRUD application using:

Java OOP (Encapsulation, Abstraction, Interfaces)

JDBC database connection

RegEx validation

MySQL database

JTable for viewing records

 Features
 ----------

Add Student

View / Load Student Records

Update Student

Delete Student

Clear Input Fields

Data validation using RegEx

Handles SQL exceptions safely

 Project Structure
 ------------------
 
/src
   /model
   /db
   /dao
   /service
   /ui
   /util

/sql
   create_db.sql

/screenshots
   insert.png
   display.png
   update.png
   delete.png

 Database Setup
 --------------

Run this file in MySQL:

sql/create_db.sql

This creates:

Database: studentdb

Table: students

How to Run the Application
---------------------------

Open project in Eclipse

Add MySQL JDBC driver (mysql-connector-j.jar)

Update your MySQL password in DBConnection.java

Run the file:

src/ui/MainUI.java

Screenshots
--------------

Screenshots are stored in:

/screenshots/
