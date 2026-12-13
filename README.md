# Student Management REST API #

A REST API for managing student records using Spring Boot, Spring Data JPA, and MySQL. It supports creating, viewing, updating, and deleting students.

## Features

- Add a student
- Get all students
- Get a student by ID
- Update a student
- Delete a student
- Store student records in MySQL

## Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven

## Student Fields

Each student record contains:

- `id` — generated automatically
- `name`
- `email`
- `course`
- `age`

## Getting Started

### Prerequisites

- Java version configured for this project
- MySQL Server
- Maven, or the Maven wrapper included in the project

### Database Setup

Create a MySQL database named `student_management`.

Configure the database URL, username, and password in `src/main/resources/application.properties`. Keep your actual database credentials private; do not commit them to GitHub.

### Run the Application

Import the project into Spring Tool Suite (STS) as an existing Maven project. Wait for Maven dependencies to finish downloading, then run `StudentManagementApplication` as a Spring Boot App.

The API runs locally at:

`http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get a student by ID |
| POST | `/api/students` | Add a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## Example Request

To add a student, send a `POST` request to `/api/students` with a JSON body like this:

```json
{
  "name": "Amit Sharma",
  "email": "amit.sharma@example.com",
  "course": "Java",
  "age": 20
}