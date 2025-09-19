Feature: Login into the application
@regression 
  Scenario: Successful Login with Valid Credentials
    Given User launch the browser Chrome
    When User opens URL "https://automationteststore.com/index.php?rt=account/login"
    And User enters Login name as "abhishek_rana" and Password as "Anitarana@1989"
    And User click on the Login button
    Then Page Title should be "My Account"
    And Go To Account button
    When User click on Log out button
    Then Page Title before login should "Account Logout"
    And close browser

    @sanity
  Scenario Outline: Successful Login with Valid Credentials DDT
    
		Given User launch the browser Chrome
    When User opens URL "https://automationteststore.com/index.php?rt=account/login"
    And User enters Login name as "<email>" and Password as "<password>"
    And User click on the Login button
    Then Page Title should be "My Account"
    And Go To Account button
    When User click on Log out button
    Then Page Title before login should "Account Logout"
    And close browser 
    
    Examples:
		|email|password|
		|abhishek_rana|Anitarana@1989|