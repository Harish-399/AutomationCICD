
@tag
Feature: Error Validation

@ErrorValidation
Scenario Outline: 
	Given I landed on Ecommerce Page
	When Logged in with username <name> and password <password>
	Then "Incorrect email password." message is displayed
	
	Examples:
|	name						| password	|	
|	harishmenaganti@gmail.com	|Hari@000	|