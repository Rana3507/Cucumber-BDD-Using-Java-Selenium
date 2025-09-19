Feature: Fragrance Shopping
@regression
  Scenario: Mens Fragrance Order Checkout
    Given User launch the browser Chrome
    When User opens URL "https://automationteststore.com/index.php?rt=account/login"
    And User enters Login name as "abhishek_rana" and Password as "Anitarana@1989"
    And User click on the Login button
  	And Click on Fragrance Section
  	And Click on Mens Category
  	Then Select the perfume Armani Code Sport
  	And Select the Quantity "4"
  	And  Add Armani Code Sport To Cart
  	And Click on Checkout button
  	Then Click on Confirm button
  	And Order Page Title should be "Shopping Cart"
  	And Close Browser