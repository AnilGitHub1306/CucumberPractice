Feature: LogIn Functionality
Register user should be able to login to successful account details.

Background:
Given User enter the url

@all @login @validecredentials @regression
Scenario Outline: Login with valide credentials.
When User enter the valide username <Username>
And User enter the valide password <Password>
And click on login button.
Then User should able to login successfully.
Examples:
|Username			|Password	|
|admin				|admin123	|
|admin1				|admin124	|
|admin2				|admin125	|


@all @regression
Scenario: Login with invalide credentials.
When User enter the invalide username "xyz".
And User enter the invalide password "xyz123".
And click on login button.
Then User should get proper warning massage.

@smoke
Scenario: Login with valide username and invalide password.
When User enter the valide username "admin".
And User enter the invalide password "xyz123".
And click on login button.
Then User should get proper warning massage.

@all 
Scenario: Login with invalide username and valide password.
When User enter the invalide username "xyz".
And User enter the valide password "admin123".
And click on login button.
Then User should get proper warning massage.

@all @smoke
Scenario: Login without providing the any credential.
When User do not enter any username.
And User do not enter any password.
And click on login button.
Then User should get proper warning massage.



