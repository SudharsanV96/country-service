Country Service API:
Overview:
This Spring Boot application provides a REST API to fetch country details using an external service and transform the response with additional business logic.

Build Instructions:
mvnw.cmd clean install
This will basically:
Download dependencies
Compile code
Run tests

Run Instructions
mvnw.cmd spring-boot:run
OR from Eclipse:
Right click → Run As → Java Application

Application will start at:
http://localhost:8080

API Endpoint
GET /countries/{code}
Example:
GET http://localhost:8080/countries/US

Sample Response
{
  "countryCode": "US",
  "name": "United States",
  "capital": "Washington, D.C.",
  "region": "Americas",
  "currencies": ["USD"],
  "languages": ["English"],
  "borders": ["CAN", "MEX"],
  "sizeCategory": "LARGE"
}

Business Logic
The sizeCategory is determined based on population:

SMALL → population < 1,000,000
MEDIUM → 1,000,000 – 10,000,000
LARGE → population > 10,000,000

Error Handling
400	Invalid country code
404	Country not found
502	External API failure

Test Instructions:

Run tests using:
mvnw.cmd test

Test Coverage:

Unit Tests:
Mapper (data transformation & business logic)
Service (mocked dependencies)

Integration Test:
External API mocked using MockRestServiceServer

Design Rationale

The application is designed using a layered architecture to ensure clean separation of concerns:

🔹 Controller Layer

Handles HTTP requests and delegates processing to the service layer.

🔹 Service Layer

Contains business logic, input validation, and orchestrates calls between client and mapper.

🔹 Client Layer

Responsible for calling the external API (restcountries.com).
This separation improves testability and allows easy replacement of external services.

🔹 Mapper Layer

Transforms external API response into internal response format and applies business rules such as sizeCategory.

Key Design Decisions:

RestTemplate injected as a Spring bean
→ Improves testability and avoids tight coupling

External API isolated in client layer
→ Enables mocking and better maintainability

Centralized exception handling (@RestControllerAdvice)
→ Clean and consistent error responses

Defensive programming (null checks)
→ Prevents runtime exceptions

Project Structure

controller/
service/
client/
mapper/
model/
exception/
config/

External API Used
https://restcountries.com/v3.1/alpha/{code}

