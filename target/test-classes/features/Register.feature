Feature: Register user
User should be able to create an account
@Test1
Scenario Outline: Register user with valid Personal Details
With valid personal details user should allow to create an account.
Given user navigate to register page
When user enter first name <fn>
And user enter Last Name <LastName>
And user enter E-Mail <EMail>
And user enter Telephone <Telephone>
And user enter Password <Password>
And user enter Password Confirm
And user select No from newsletter 
And click on Privacy policy checkbox
And click on continue
Then user should able to see the “Your Account Has Been Created!” message
Examples:
|fn|LastName|EMail|Telephone|Password|
|test|test|teste@gmail.com|123455|test|
|test1|test1|teste1@gmail.com|1234556|test|