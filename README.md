📘 Grade Management System (Java)
📌 Project Overview

The Grade Management System is a console-based Java application designed to manage student academic records efficiently.
It allows users to store student marks, calculate averages, assign grades, and generate performance reports using arrays and control flow concepts.

This project is developed as part of Week 2: Control Flow & Arrays, focusing on practical implementation of:

Loops

Switch statements

Arrays & 2D arrays

Methods & return types

Input validation

Error handling (try-catch)

🎯 Objectives

Store student names and marks for multiple subjects

Calculate averages, grades, and performance statistics

Provide a menu-driven interactive system

Apply clean modular Java programming practices

🛠️ Technologies Used

Language: Java

Concepts: Arrays, OOP, Control Flow, Exception Handling

IDE: Any Java-supported IDE (IntelliJ, Eclipse, VS Code)

Input Method: Console (Scanner)

📂 Project Structure
GradeManagementSystem/
├── src/
│   ├── GradeManagementSystem.java   
│   ├── StudentGrade.java            
│   ├── GradeCalculator.java         
│   ├── ReportGenerator.java         
│
│
└── README.md

⚙️ Setup & Installation Guide
1️⃣ Prerequisites

Java JDK 8 or higher

Basic command-line knowledge

2️⃣ Steps to Run
javac *.java
java GradeManagementSystem


Or run directly from your IDE.

📋 Functional Features
🔹 Student Management

Add student names

Enter marks for 5 subjects

Validate marks (0–100)

🔹 Calculations

Student-wise average

Grade assignment (A+, A, B, C, D, F)

Subject-wise averages

🔹 Reports

Overall performance summary

Grade distribution

Student averages with grades

📊 Grade Criteria
Average Marks	Grade
90 – 100	A+
80 – 89	A
70 – 79	B
60 – 69	C
50 – 59	D
< 50	F
🧠 Algorithms & Logic Used
Average Calculation
Average = (Sum of subject marks) / Number of subjects

Grade Assignment

Implemented using if-else ladder

Based on calculated average

Data Storage

StudentGrade[] array for students

double[] array for subject marks

🧪 Testing & Validation
✔ Test Cases Covered

Invalid menu input

Marks outside valid range

Empty student list

Maximum student capacity

✔ Validation Techniques

try-catch blocks

Range checking (0–100)

Safe menu navigation

📸 Sample Output
=== GRADE MANAGEMENT SYSTEM ===
1. Add Student Marks
2. View All Students
3. Calculate Averages
4. Generate Report
5. Exit

🧩 Project Options Implemented

✅ Standard Version

Grade categorization

Performance reports

Modular code structure

🔜 Future upgrade possible:

File persistence

Sorting & ranking

GUI version

🚀 Future Enhancements

Store data using files (CSV / TXT)

Add search by student name

Implement sorting (Top performers)

Convert to GUI using JavaFX or Swing

🧾 Submission Checklist

✔ Source code
✔ README.md
✔ Documentation
✔ Sample output
✔ Clean structure
✔ Input validation

\