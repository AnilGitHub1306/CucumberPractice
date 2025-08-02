Feature: Register functionality.

Background:
Given User navagate to the register account page

@all 
Scenario: Register with mandatory field
When User enter firstname "anil" in firstname text field
And User enter lastname "adhav" in lastname text field
And User enter emailaddress "aniladhav324@gmail.com" in emailaddress text field
And User enter telephone "1234567890" in telephone text field
And User enter password "admin123" in password text field
And User enter password "admin123" in password confirm text field
And user select privacy police field
And User click on continue button
Then Account gets successfully created

@all 
Scenario: Register with all the field
When User enter firstname "anil" in firstname text field
And User enter lastname "adhav" in lastname text field
And User enter emailaddress "aniladhav324@gmail.com" in emailaddress text field
And User enter telephone "1234567890" in telephone text field
And User enter password "admin123" in password text field
And User enter password "admin123" in password confirm text field
And Select yes for newsletter
And user select privacy police field
And User click on continue button
Then Account gets successfully created

@all 
Scenario: Rgister without providing any field
When user do not enter any details to any field
And Clicks on continue button
Then Warning massages should be displayed for manditory field

@all 
Scenario: Register with duplicate email address
When User enter firstname "anil" in firstname text field
And User enter lastname "adhav" in lastname text field
And User enter emailaddress "aniladhav324@gmail.com" in emailaddress text field
And User enter telephone "1234567890" in telephone text field
And User enter password "admin123" in password text field
And User enter password "admin123" in password confirm text field
And Select yes for newsletter
And user select privacy police field
And User click on continue button
Then Warning massage about the duplicate email address should be displayed

@all
Scenario: Register the user with mandatory all the field
When user enter the below details
|firstname|anil|
|lastname|adhav|
|emailaddress|aniladhav324@gmail|
|telephone|1234567890|
|password|admin123|
And user select privacy police field
And User click on continue button
Then Account gets successfully created





