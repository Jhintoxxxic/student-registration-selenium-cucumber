# Student Registration Form Automation

This project automates the Student Registration Form from Tutorialspoint using Selenium WebDriver, Cucumber, Java, Maven and JUnit.

## Assignment

Assignment 4: Upload the project to a Git repository.

Selected option:

Option 2: Automate Student Registration Form

Website:

https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php

## Technologies Used

- Java
- Maven
- Selenium WebDriver
- Cucumber
- JUnit
- IntelliJ IDEA
- Google Chrome

## Test Scenario

The automated test opens the Student Registration Form and fills in the following fields:

- Name
- Email
- Gender
- Mobile number
- Date of birth
- Subject
- Hobby
- Current address
- State
- City

After filling in the form, the test submits it and verifies that the test flow is completed successfully.

## Project Structure

```text
student-registration-selenium-cucumber
│
├── pom.xml
├── README.md
├── .gitignore
│
└── src
    └── test
        ├── java
        │   ├── runner
        │   │   └── TestRunner.java
        │   └── steps
        │       └── StudentRegistrationSteps.java
        │
        └── resources
            └── features
                └── student_registration.feature