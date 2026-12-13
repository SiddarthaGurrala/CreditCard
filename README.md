# Spring Boot

- `src/main/java/com/example/demo/HelloController.java` — REST endpoints
- `src/main/resources/application.properties` — config (runs on port 8081)
- DevTools restarts the app when you recompile

`./mvnw spring-boot:run` starts automatically in the terminal. Add
dependencies to `pom.xml`.
# Automated Credit Card Origination System

## 1. Project Overview

The Automated Credit Card Origination System is a backend application developed using Java and Spring Boot to automate the credit card application and approval process.

The system accepts applicant details, evaluates eligibility based on annual income and credit score, and automatically approves or rejects applications. For approved applicants, it generates a virtual credit card with a suitable credit limit and card tier.

The application also supports secure card activation using a four-digit PIN stored as a BCrypt hash.

## 2. Features

- Submit credit card applications through REST APIs.
- Validate applicant details using Spring Bean Validation.
- Automatically evaluate applications based on eligibility rules.
- Approve or reject applications.
- Generate virtual cards for approved applicants.
- Assign STANDARD and PREMIUM card tiers.
- Set credit limits based on annual income.
- Prevent duplicate approved applications using National ID.
- Activate virtual cards using a four-digit PIN.
- Secure PIN storage using BCrypt hashing.
- Persist application and card data in PostgreSQL.
- API documentation and testing through Swagger UI.

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM and entity mapping |
| PostgreSQL | Relational database |
| Bean Validation | Input validation |
| Spring Security Crypto | BCrypt PIN hashing |
| Maven | Build and dependency management |
| Swagger / OpenAPI | API documentation |
| JUnit / Mockito | Unit testing |

## 4. Application Eligibility Rules

| Condition | Result |
|---|---|
| Credit score below 600 | Rejected |
| Annual income below 20,000 | Rejected |
| Meets both eligibility conditions | Approved |
| Annual income 80,000 or above | PREMIUM card |
| Annual income below 80,000 but eligible | STANDARD card |

### Card Limits

| Card Tier | Credit Limit |
|---|---:|
| STANDARD | 3,000 |
| PREMIUM | 10,000 |

Rejected applications are also stored in the database with a rejection reason.

## 5. REST API Endpoints

### Submit Application

**POST** `/api/applications`

Accepts applicant information and evaluates eligibility.

Sample Request:

```json
{
  "applicantName": "Rahul Sharma",
  "email": "rahul@example.com",
  "nationalId": "TEST123456",
  "annualIncome": 90000,
  "creditScore": 750
}
```

Expected result: Application approved and a virtual card created.

### Activate Virtual Card

**POST** `/api/cards/{cardId}/activate`

Activates a virtual card using a four-digit PIN.

Sample Request:

```json
{
  "pin": "1234"
}
```

The PIN is stored securely as a BCrypt hash.

## 6. Database Design

The system uses PostgreSQL to store application and virtual card information.

### Applications Table

Stores:
- Application ID
- Applicant name
- Email
- National ID
- Annual income
- Credit score
- Application status
- Rejection reason
- Creation timestamp

### Virtual Cards Table

Stores:
- Card ID
- Card number
- CVV
- Expiry date
- Card tier
- Credit limit
- Activation status
- PIN hash

## 7. Installation and Setup

### Prerequisites

- Java 17 or later
- PostgreSQL 17
- Git
- Visual Studio Code
- Maven Wrapper

### Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd automated-credit-card-origination-system
```

### Configure PostgreSQL

Create a database named:

```sql
CREATE DATABASE creditcard_db;
```

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/creditcard_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_POSTGRES_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

Keep your database password private and do not commit real credentials to GitHub.

### Run Application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

## 8. Swagger API Testing

Open the following URL after starting the application:

http://localhost:8080/swagger-ui/index.html

Swagger UI can be used to submit applications, activate cards, and test API responses.

## 9. Expected Outcomes

- Automated application approval and rejection.
- Reduced manual processing.
- Secure card activation.
- Database-backed application records.
- REST APIs suitable for frontend integration.

## 10. Future Enhancements

- Integration with a real credit bureau.
- Email and SMS notifications.
- Fraud detection using machine learning.
- Role-based access control.
- Application status tracking dashboard.
- Secure card details viewing.
- Deployment to cloud infrastructure.

## Author

Automated Credit Card Origination System

**Project Type:** Backend REST API Application
