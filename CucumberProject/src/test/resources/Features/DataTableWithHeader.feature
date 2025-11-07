Feature: User want to login Orange HRM site
Scenario: User want to login with valid credentials
Given Login the Orange HRM site
When Enter the below credentials
	    | User    | Password |
  | Admin| admin123 |
Then user can able to login successfully