STI COLLEGE BALIUAG - LIBRARY BOOK BORROWING SYSTEM
===================================================

PROJECT OVERVIEW
----------------
A basic web-based library management application built with Java Spring Boot.
It has a browser-based interface for managing books, students, borrowing
transactions, and book returns.

TOOLS AND TECHNOLOGIES
----------------------
- Programming language: Java 21
- Framework: Spring Boot 3.5.7
- Build tool: Maven
- Frontend: HTML, CSS, JavaScript
- Template engine: Thymeleaf
- Database: None (sample data is stored in memory)
- Recommended editor: Visual Studio Code
- Online development option: GitHub Codespaces

MAIN FEATURES
-------------
1. Dashboard showing total book copies, available copies, borrowed books,
   and registered students.
2. Book management: add, edit, delete, and view books.
3. Student management: register and view students.
4. Borrowing: select a registered student and an available book.
5. Return processing: mark a borrowed book as returned and update availability.
6. Borrowing records: view transaction history and loan status.
7. Basic validation: required fields, duplicate student numbers, unavailable
   books, and a maximum of three active loans per student.

START HERE
----------
Open the project folder. The main application file is:

src/main/java/com/sti/library/LibrarySystemApplication.java

HOW TO RUN IN GITHUB CODESPACES
-------------------------------
1. Upload this ZIP to a GitHub repository, or extract it and upload the
   project files to a repository.
2. Open the repository on GitHub.
3. Click the green "Code" button, then choose "Codespaces".
4. Click "Create codespace on main".
5. Wait for the online VS Code editor to finish loading.
6. Open Terminal > New Terminal.
7. Check that Java and Maven are available:

   java -version
   mvn -version

8. In the terminal, run:

   mvn spring-boot:run

9. Wait until Spring Boot reports that the application has started.
10. Open the "Ports" tab in Codespaces. Find port 8080 and click the
    link/open-in-browser icon.

HOW TO RUN ON A MAC WITH VS CODE
--------------------------------
Requirements: Java 21, Maven, and Visual Studio Code.

1. Extract the ZIP file.
2. Open the extracted STI-Library-Book-Borrowing-System folder in VS Code.
3. Open Terminal > New Terminal.
4. Run:

   mvn spring-boot:run

5. Open this address in your browser:

   http://localhost:8080

HOW TO USE THE SYSTEM
---------------------
1. Open the Dashboard.
2. Select Book Management to add or edit books.
3. Select Students to register a student.
4. Select Borrow a Book.
5. Choose the student and an available book, then click Confirm borrowing.
6. Open Borrowing Records to see the transaction.
7. Click Mark returned when the book is returned.

SAMPLE LOGIN
------------
This academic demo does not include a login page or user authentication.
It opens directly to the library dashboard.

SAMPLE DATA
-----------
The system starts with five sample book titles and three sample students.
You may add more through the interface.

IMPORTANT LIMITATIONS
---------------------
- No database is connected. Data is stored in application memory.
- Any books, students, and transactions added during a session will reset
  when the application is stopped or restarted.
- The sample borrowing period is seven days.
- A student may have up to three active borrowed books at one time.
- This is a classroom demonstration project, not a production library system.
- No overdue fine calculation, barcode scanning, or login security is included.

PROJECT STRUCTURE
-----------------
pom.xml
README.txt
src/
  main/
    java/com/sti/library/
      LibrarySystemApplication.java
      controller/LibraryController.java
      model/Book.java
      model/Student.java
      model/BorrowRecord.java
      service/LibraryService.java
    resources/
      application.properties
      templates/
        fragments.html
        layout.html
        dashboard.html
        books.html
        edit-book.html
        students.html
        borrow.html
        records.html
      static/
        css/style.css
        js/app.js

GROUP DETAILS
-------------
System title: STI College Baliuag - Library Book Borrowing System
Section and group: [Enter section and group]
Members: [Enter all 4-6 members]
Tools and language: Java 21, Spring Boot, Maven, Thymeleaf, HTML, CSS,
JavaScript, GitHub Codespaces / Visual Studio Code
Start here: src/main/java/com/sti/library/LibrarySystemApplication.java

Before submission, replace the group details above with your actual details.
Test the normal borrowing and return flow and at least one invalid input.
