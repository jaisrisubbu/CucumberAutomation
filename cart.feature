Feature:
Bookcart Application demo

Background:                                                                     
Given User should open the application

@E2E
Scenario Outline:

And User should search the "<book>" on the textfield
And User should click on the search icon
And User should click on the add to cart button
Then Book should be updated in the cart page

Examples:

|book|
|Cauliflower|
