
Feature: User wants to login Orange HRM site
@positive
Scenario: User need to login with valid credentials
Given Login Orange HRM site
When user needs to enter username as "Admin"
When user needs to enter password as "admin123"
When click on the login button
Then user should be able to login successfully