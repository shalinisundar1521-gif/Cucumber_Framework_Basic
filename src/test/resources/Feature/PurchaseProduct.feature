@task3
Feature:Purchase the product

Scenario Outline: Verify the Purchase product in Amazon WebPage
Given User is on the Amazon Registration page
When User click on My Account 
And User enter the username "<mobileNo>"
When User click on the Continue button
And User enter the password "<password>"
And User click on Sign-In button
Then User is search the product "<productName>"
And User is click on the product
And User should add product to Add to cart
Then User click on cart
And User view the product details
And User click on Proceed to Buy 
Then User select the Payment method
And User click on use this UPI
Then User click on Pay with UPI
And User should verify the purchase product success message "successfully purchased"

Examples:
| mobileNo | password |productName|message|
|9384490534|Shalini@15|Sony ps5|Sign Out successfully|

