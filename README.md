# ShopEase – QA Automation Framework

## Overview
ShopEase is a Selenium-based QA Automation framework built to automate functional and
regression test cases for a web application.  
The framework follows the **Page Object Model (POM)** and is implemented using
**Java, Selenium WebDriver, TestNG, and Maven**.

This project demonstrates real-world QA automation practices including UI automation,
API testing, and scalable framework design.

---

## Technology Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Rest Assured (API Testing)
- Eclipse IDE
- Google Chrome

---

## Project Structure
shopease-qa-automation
│
├── src/test/java
│ ├── base – WebDriver setup and teardown
│ ├── pages – Page Object classes
│ ├── tests – Test cases
│ ├── api – API automation tests
│ └── utilities – Reusable helper classes
│
├── pom.xml
├── testng.xml
└── README.md


---

## Automated Test Coverage

### UI Automation
- Login functionality validation
- Page interactions using POM
- Stable execution using explicit waits

### API Automation
- Login API validation
- HTTP response verification

---

## How to Run Tests

### Run from Eclipse
1. Right-click `LoginTest.java`
2. Select **Run As → TestNG Test**

### Run using Maven
```bash
mvn clean test
