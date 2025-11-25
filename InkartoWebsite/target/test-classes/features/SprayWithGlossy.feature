@wishList
Feature: user retive the spary which is Glossy
Scenario: Succesessfully retived the GlossyProducts
		Given user landed on inkarto main page
		When user hover mouse on the "Art supplies"
		And hover the mouse on "paints"
		And user click on the "spary" from dropdow list
		Then user navigates to page of spray Products
		And user scroll to down to check sparys
		Then retives the list of spary conatins"Glossy"
