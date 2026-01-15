Feature: Search
Searching of various categories of product
@Preprod
Scenario: Search for product under Mobile category
Using search functionality user should be able to search for the mobiles
Given Visit website as guest user
When user select the mobile category
And click on the search icon
Then user should able to see the various mobiles 

Scenario: Search for product under TV category
Given Visit website as guest user
When user select the TV category
And click on the search icon
Then user should able to see the various TV