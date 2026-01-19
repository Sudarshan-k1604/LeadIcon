Rule Engine API - Backend Assignment
Overview
This is a Spring Boot-based Rule Engine API built for Leadicon Technologies. The system allows users to dynamically configure transaction rules and evaluate lists of transactions against those rules in real-time.

Key Features
Dynamic Evaluation: Uses Spring Expression Language (SpEL) to evaluate string-based rules against Java objects without hardcoded if-else logic.

In-Memory Storage: Rules are stored in a thread-safe CopyOnWriteArrayList to meet the "no database" requirement.

Modular Architecture: Clean separation between Controller, Service, and Model layers.

Tech Stack
Language: Java 17+

Framework: Spring Boot 3.x

Build Tool: Maven

Evaluation Engine: SpEL (Spring Expression Language)

How to Run
Clone/Extract the project folder.

Open a terminal in the project root.

Run the command:

Bash

./mvnw spring-boot:run
The API will be available at http://localhost:8080.

API Documentation & Example Test Case
1. Add Rules
Endpoint: POST /api/rules

Description: Stores a list of rules in memory.

Input (JSON):

JSON

[
  "type == 'credit'",
  "category == 'electronics'",
  "amount > 5000"
]
2. Evaluate Transactions
Endpoint: POST /api/evaluate

Description: Filters transactions. A transaction is returned if it matches at least one active rule.

Input (JSON):

JSON

[
  { "id": 1, "amount": 150.0, "type": "debit", "category": "electronics" },
  { "id": 2, "amount": 12000.0, "type": "debit", "category": "auto" },
  { "id": 3, "amount": 400.0, "type": "credit", "category": "clothing" },
  { "id": 5, "amount": 5500.0, "type": "credit", "category": "electronics" }
]
Output (JSON):

JSON

[
  { "id": 1, "amount": 150.0, "type": "debit", "category": "electronics" },
  { "id": 2, "amount": 12000.0, "type": "debit", "category": "auto" },
  { "id": 3, "amount": 400.0, "type": "credit", "category": "clothing" },
  { "id": 5, "amount": 5500.0, "type": "credit", "category": "electronics" }
]
Evaluation Logic Explanation:
ID 1: Included (Matches category == 'electronics').

ID 2: Included (Matches amount > 5000).

ID 3: Included (Matches type == 'credit').

ID 5: Included (Matches all three rules: type == 'credit', category == 'electronics', and amount > 5000).

3. Get Rules (Optional)
Endpoint: GET /api/rules

Output: Returns the current list of active rules stored in memory.

