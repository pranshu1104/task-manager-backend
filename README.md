Task Manager – Spring Boot REST API

Task Manager is a Spring Boot–based REST API that allows users to create, view, update, and delete tasks.
The project demonstrates backend fundamentals such as RESTful API design, layered architecture,
input validation, error handling, and software testing concepts.

Tech Stack
- Java
- Spring Boot
- Spring Web (REST)
- In-memory storage (List) / JPA-ready
- 
API Endpoints

GET /tasks
Fetch all tasks

POST /tasks
Create a new task

PUT /tasks/{id}
Update an existing task

DELETE /tasks/{id}
Delete a task

Testing
- Designed and documented manual test cases following STLC principles
- Performed positive and negative testing on all core API endpoints
- Created reproducible test scenarios to validate request handling and error cases
- Prepared the project structure with automation readiness in mind for future API and UI test automation

How to Run
1. Clone the repository
2. Open the project in an IDE
3. Run the Spring Boot application
4. Access the APIs at http://localhost:8080

Notes
This project focuses on building a clear understanding of backend request flow,
REST principles, and software testing fundamentals.
Automation testing (API and UI) can be added incrementally on top of the existing structure.
