# Simple Quiz System – Java Console Application

## Project Overview
This is a Java console-based quiz system that allows users to register, log in, choose a quiz category, answer questions, and receive a score.
It demonstrates object-oriented programming, modular design, file handling, user input validation, and collection-based data management.

## Features
- User Login & Signup (CSV-based)
- Three Quiz Categories:
  - Cinema
  - Cricket
  - General Knowledge
- Supports MCQ and Fill-in-the-Blank questions
- Automatic score calculation
- Stores users and quiz results in CSV files
- Modular OOP design using classes, interfaces, and inheritance
- Easy to extend and maintain

## Folder Structure
Simple-quiz-System/
│
├── src/Simple_Quiz_System/
│   ├── AuthService.java
│   ├── CinemaQuiz.java
│   ├── CricketQuiz.java
│   ├── FileManager.java
│   ├── FileQuestionLoader.java
│   ├── GeneralKnowledgeQuiz.java
│   ├── InputUtils.java
│   ├── Participant.java
│   ├── Question.java
│   ├── QuizApp.java
│   ├── QuizCategory.java
│   ├── QuizEngine.java
│   ├── Result.java
│   └── User.java
│
├── questions/
│   ├── cinema_questions.txt
│   ├── cricket_questions.txt
│   └── gk_questions.txt
│
├── users.csv
├── quiz_results.csv
└── README.md

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- File Handling (CSV + TXT)
- Collections Framework (ArrayList)
- Basic algorithms and loops
- Exception handling

## How to Run
1. Install Java JDK (8 or above)
2. Open the project in any Java IDE (VS Code, IntelliJ, Eclipse)
3. Compile the Java files:
   javac src/Simple_Quiz_System/*.java
4. Run the application:
   java Simple_Quiz_System.QuizApp

## About CSV Files
### users.csv
Stores registered user details in the format:
username,password,name,rollNo

### quiz_results.csv
Stores each quiz attempt in the format:
username,category,score

## Authors
S. Sahasra  
P. Tejaswini  
G. Sai Pavani  
Manasvi Ghag  
Angela Jose  
V. Vaishnavi
