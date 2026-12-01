# Smart Task Manager

A console-based Java application that demonstrates Object-Oriented Programming (OOP) principles through a task management system. The project supports task creation, status management, searching, validation, and notification handling while following clean object-oriented design practices.

## Key Features

- Create and manage tasks
- Search tasks by unique ID
- Update task status (TODO, IN_PROGRESS, DONE)
- Prevent duplicate task creation
- Input validation and error handling
- Support multiple task types
- Notification service integration
- Menu-driven console interface

## Architecture & Design

### Core OOP Concepts

- **Encapsulation** - Domain objects protect internal state through controlled access.
- **Composition** - A `Task` owns a `User`.
- **Inheritance** - Specialized task types extend the base `Task`.
- **Polymorphism** - Task-specific behavior is resolved at runtime.
- **Abstraction** - Interfaces define contracts for actions and notifications.
- **Dependency Injection** - Notification implementations are injected into services.

### Class Structure

```text
Task
├── DevelopmentTask
└── MaintenanceTask

TaskAction
└── CompleteTaskAction

NotificationService
├── EmailNotificationService
└── SmsNotificationService

TaskManager
TaskService
User
TaskStatus
```

## Project Structure

```text
src/
├── action/
├── manager/
├── model/
└── service/
```

## Operations Supported

- Add Task
- Search Task
- Update Status
- Display All Tasks

## Validation Rules

- Task ID must be unique
- Task ID must be positive
- Task title cannot be empty
- Priority must be LOW, MEDIUM, or HIGH
- Status must be TODO, IN_PROGRESS, or DONE

## Sample Workflow

```text
1. Add Task
2. Search Task
3. Update Task Status
4. Display Tasks
5. Exit
```

## Technologies Used

- Java
- Java Collections Framework
- Object-Oriented Design Principles

## Skills Demonstrated

- Java Core Programming
- OOP Design
- SOLID Fundamentals
- Collections Framework
- Interfaces & Abstraction
- Inheritance & Polymorphism
- Exception Handling
- Dependency Injection
- Clean Code Practices


## Author

### Hrushikesh Panda

Backend-focused Java developer with experience in telecom applications, SIP/JSR-289 systems, and Core Java development.