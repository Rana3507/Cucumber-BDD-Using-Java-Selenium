Feature: Facewash Shopping
@sanity
  Scenario: Facewash Order Checkout
    Given User launch the browser Chrome
    When User opens URL "https://automationteststore.com/index.php?rt=account/login"
    And User enters Login name as "abhishek_rana" and Password as "Anitarana@1989"
    And User click on the Login button
  	And Click on Makeup Section
  	And Click on Face
  	Then Select the Blush Delicate Oil-Free Powder Blush
  	And Select the Blush color Brilliant Berry
  	And Select the Quantity "2"
  	Then Add Blush To Cart
  	And Click on Checkout button
  	Then Click on Confirm button
  	And Order Page Title should be "Shopping Cart"
  	And Close Browser
  	