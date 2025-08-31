# day3assigment1dryworkflow
day3assigment1dryworkflow
# Restful Booker API Workflow Test Project (Java)

## Overview
This project automates API workflow tests for the [Restful Booker API](https://restful-booker.herokuapp.com/apidoc/index.html) using Java, JUnit 5, and Rest Assured. It demonstrates clean code, reusable utilities, logical test organization, and proper setup/teardown.

## Project Structure
- `src/test/java/tests/` - Contains API workflow test cases
- `src/test/java/utils/` - Contains reusable utilities (API client)
- `pom.xml` - Maven dependencies and build config

## Setup Instructions
1. **Install Java 11+ and Maven**
2. **Install dependencies and run tests**
	```
	mvn test
	```

## Test Scenario Automated
- Create a booking
- Get the booking and assert details
- Update the booking and assert changes
- Delete the booking and confirm deletion

## Notes
- All reusable code is in `src/test/java/utils/ApiClient.java`
- Tests are organized in `src/test/java/tests/BookingWorkflowTest.java`
- Setup and teardown are handled with JUnit annotations
- Assertions are included for all API responses
