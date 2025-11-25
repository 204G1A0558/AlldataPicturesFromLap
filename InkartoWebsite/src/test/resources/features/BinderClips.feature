@Sanity
Feature: user retrive the BinderClips from inkarto
Scenario: Scuccessfully retrived BinderClips
		Given user is on to the inkarto Page
		When user click on search Icon
		And user search for "files"
		Then user redirect to page of product under "files"
		When user scroll to Select Checkbox "Binderclips"
		Then user retrive the list of product BinderClips
