@Feildlevel
Feature: User Retrive data from InKarto
Scenario: Successfully retrived Followers
		Given user is on to the inkarto
		When user see Followers  of website on top
		Then Retrive the number of followers
#@Feildlevel	
#Scenario: Successfully retived the Stationary		
		When user hover mouse on to stationary
		And user hover the mouse to subMenu stickyNotes
		Then user retrive the list of notes
#@Feildlevel		
#Scenario: Successfully checked for presence of QuillingPaper 		
		When user hover mouse on to Craft Materail
		And user goes to submenu hover mouse to paper
		Then user check weather QullingPaper dispaly or not
#@Feildlevel		
#Scenario: Successfully retived the Data for Connect with Inkarto		
		When user scroll down to footer connectt with us
		Then retrive the data of connect with us
#@Feildlevel		
#Scenario: Successfully get Support Urls from Inkarto		
		When user scroll down to SupportInkarto
		Then retrive the Hyperlinks of the website
#@Feildlevel		
#Scenario: Successfully Validated the Email for Lets get in Touch		
		When user scroll down to letsGet in touch
		And user give wroong credential
		And click on the subscribe 
		Then user will get the erros message
		 
		