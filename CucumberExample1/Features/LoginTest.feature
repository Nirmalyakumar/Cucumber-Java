Feature: Checking Login & Logout Functionality

Scenario: Successful Login with Valid Credentials
	Given User should open Chrome Browser
	When User should Enter URL in Browser
	When User should navigate Home page
	And Enter Username and Password in Edit Box
	And Click on Login PushButton
	Then Message Displayed Login Successfully
	

