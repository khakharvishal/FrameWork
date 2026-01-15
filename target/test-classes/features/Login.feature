Feature: Login Feature
	As a user he/she can access their account using login.
@Sanity
Scenario Outline: Login with valid credentials
Given User navigate to login page
When User enter valid email address <username>
And User enter valid password <password>
And Click on login button
Then User should login successfully
Examples:
|username|password|
|testvk@gmail.com|testvk234|
|testvk1@gmail.com|testvk12345|
|testvk2@gmail.com|testvk123|

@Regression
Scenario: Login with valid credentials
Given User navigate to login page
When User enter valid email address "testvk1@gmail.com"
And User enter valid password "testvk@12345"
And Click on login button
Then User should login successfully