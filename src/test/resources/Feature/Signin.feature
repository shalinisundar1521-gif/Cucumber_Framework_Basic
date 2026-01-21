
Feature: Verify Amazon product Purchase

Background:
Given User is on the Amazon Registration page
When User click on My Account 



@task
Scenario Outline: Verify Amazon User Registration with valid credentials
And User enter the username "<mobileNo>"
When User click on the Continue button
And User enter the password "<password>"
And User click on Sign-In button
Then User should verify success message after Sign-In "<message>"

Examples:
| mobileNo | password |message|
|9384490534|Shalini@15|Hello Shalini|
|9384490534|Shalini@15|Invalid Sign-In details or your password is incorrect|




