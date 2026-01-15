Feature:User Sigle Registration
Scenario: User register with single cradentials
Given User is on registration page
When user enters single registration data
|username|password|
|Test1|Test1234|
|Test2|Test2345|
Then user registration is successfull
