# csc131-project
CSC131 Project
# Description
Our project is to create a health data application that tracks and calculates user health such as sleep, exercise, and eating habits. Users can view their health data over time and obtain a healthier lifestyle through the application’s feedback based on the user’s input data.
# Features
- User account creation
- User login
- Add an exercise
- View exercise history
- Local data storage using SQLite
- Java Swing GUI
# Architecture
- UI: Handles all user interactions through Java Swing GUI.
- Processing: Processes user input, validates information, and communicates between UI and database.
- Database: Uses SQLite to store account information and exercise entries.
# Architecture diagram

<img width="610" height="764" alt="image" src="https://github.com/user-attachments/assets/29a41015-f822-4a0c-b89b-fece29e54cb1" />

# Project Structure

```text
src/
├── ui/
│   ├── AddExerciseUI.java
│   ├── AddPatientInfoUI.java
│   ├── DashboardUI.java
│   ├── LoginUI.java
│   ├── NewUser.java
│   └── ViewHealthDataUI.java
│
├── exercise/
│   ├── Exercise.java
│   └── ExerciseHistory.java
│
├── user/
│   ├── Patient.java
│   └── User.java
│
├── databasehandler/
│   └── databaseHandler.java
│
└── Main.java
```

# Development tools
- Java (JDK 8)
- SQLite
- SQLite JDBC Driver
# Compile and run
1. Place the SQLite JDBC Driver JAR file in the app directory. 
2. `javac Main.java`
3. `java -classpath ".;sqlite-jdbc-VERSION.jar" Main` where VERSION is the version of SQLite JDBC Driver you are using. If you are not using Windows, use `:` instead of `;`.
