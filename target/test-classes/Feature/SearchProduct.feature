@task2
Feature:  Search the product

Scenario Outline: Verify  the search product in Amazon WebPage
Given User is on the Amazon Registration page
When User click on My Account 
And User enter the username "<mobileNo>"
When User click on the Continue button
And User enter the password "<password>"
And User click on Sign-In button
Then User is search the product "<productName>"
And User is click on the product
And User should add product to Add to cart
And User click on Account & Lists drop down  
And User select Sign Out
Then User should verify the Sign Out Success message "<message>"

Examples:
| mobileNo | password |productName|message|
|9384490534|Shalini@15|Sony ps5|Sign Out successfully|


