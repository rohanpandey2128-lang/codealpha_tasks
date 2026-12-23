# Task 3 – Java Application Using Gradle

## Project Overview
A simple console-based Task Manager application developed using Java and Gradle as part of the CodeAlpha Internship.

## Features
- Add new tasks
- View all tasks
- Mark tasks as completed
- Validate empty task entries
- Handle invalid task numbers

## Technologies Used
- Java 21
- Gradle 8.14.3
- JUnit 5
- Jenkins

## Run the Application

```powershell
.\gradlew.bat :app:build
java -cp .\app\build\classes\java\main org.example.App
```

## Run Tests

```powershell
.\gradlew.bat :app:test
```

## CI/CD
A Jenkins pipeline is included to build and test the application on the Windows Jenkins agent.

## Author
CodeAlpha Internship – Task 3