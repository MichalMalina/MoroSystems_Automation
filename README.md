# MoroSystems Automation Test Suite

Selenium + TestNG test suite for morosystems.cz following Page Object Model.

## What's tested

**GUI** — Google search → MoroSystems homepage → Kariéra page → city filter validation

**API** — CRUD operations against the [todo-be](https://github.com/morosystems/todo-be) backend (`/tasks` endpoint)

## Future work
- Add Allure reporting
- Add google Captcha workaround or just skip google search (Captcha is hard to solve in automated tests)
- Add CI/CD with Azure Pipelines or Jenkins
- Add BrowsersStack support for cross-browser testing and real mobile devices testing

## Prerequisites
- Java 17+
- Maven 3.6+
- Chrome installed (default browser)
- For API tests: todo-be running on `localhost:8080`

## Run tests

```bash
# All tests
mvn clean test

# GUI only
mvn test -Dtest=MoroSystemsGuiTests

# API only
mvn test -Dtest=MoroSystemsApiTests
```

## Start the API backend

```bash
git clone https://github.com/morosystems/todo-be.git
cd todo-be
mvn spring-boot:run
```
