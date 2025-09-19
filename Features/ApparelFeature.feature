Feature: Apparel Shopping

@regression @sanity
  Scenario: Apparel Order Checkout
  	Given User launch the browser Chrome
    When User opens URL "https://automationteststore.com/index.php?rt=account/login"
    And User enters Login name as "abhishek_rana" and Password as "Anitarana@1989"
    And User click on the Login button
  	And Goto Apparel & Accessories Section
    And Select T-shirts section
   	Then T Shirt Page Title should be "T-shirts"
    When Select the T-shirt
    And Select the color of Shirt White
    And Select the Medium size of Shirt 
    And Select the Quantity "2"
    And Page Title should be "Designer Men Casual Formal Double Cuffs Grandad Band Collar Shirt Elegant Tie"
    #Then Validate the total price shall be "$32.00"
    And Click on the Add to Cart
    And Page Title should be "Shopping Cart"
   	#And Check the Total Price
    Then Click on Checkout button 
    #When Check the Order number
		#And Page title should be "Shopping Cart"
    And Validate the checkout text "CHECKOUT CONFIRMATION"
    Then Click on the confirm button
    #And Validate the Page Title should be "Your Order Has Been Processed!"
    And closing browser 