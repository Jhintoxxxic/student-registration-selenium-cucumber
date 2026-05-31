Feature: Student Registration Form automation

  Scenario: Fill and submit the student registration form
    Given user opens the student registration form
    When user enters name "Julia Jaarma"
    And user enters email "julia.test@example.com"
    And user selects gender "Female"
    And user enters mobile number "5123456789"
    And user enters date of birth "15-05-2000"
    And user enters subject "Computer Science"
    And user selects hobby "Reading"
    And user enters current address "Tartu, Estonia"
    And user selects state "NCR"
    And user selects city "Agra"
    And user submits the registration form
    Then the form submission should be completed