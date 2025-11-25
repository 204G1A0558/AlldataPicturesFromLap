
@DataExport
Feature: User retirve the products of LippenArt
Scenario: Successfully retrived Products
		Given the user open the Inkarto Website
		When user click on search icon 
		And user  enter the "Lippen Art" in search text box
		Then user navigate to the "Lippen Art" Page
		When user scroll upto filters
		And check the availability of stock
		And user set the price of product
		Then the user see the products of "Lippen Art"
		And user retives the list of products based on conditions above

