package StepDefinition;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObject.ApparelPage;
import PageObject.FragrancePage;
import PageObject.LoginPage;
import PageObject.MakeupPage;
import io.cucumber.java.en.*;


public class StepDef {
	public WebDriver driver;
	LoginPage loginPg;
	ApparelPage apparelPg;
	MakeupPage makeupPg;
	FragrancePage fragrancePg;

	@Given("User launch the browser Chrome")
	
	public void user_lanuch_the_browser_chrome() {
		driver = new ChromeDriver();
		loginPg = new LoginPage(driver);
		apparelPg = new ApparelPage(driver);
		makeupPg = new MakeupPage(driver);
		fragrancePg = new FragrancePage(driver);
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) {
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	}

	@When("User enters Login name as {string} and Password as {string}")
	public void user_enters_login_name_as_and_password_as(String emailAdd, String passwordAdd) {
		loginPg.enterEmail(emailAdd);
		loginPg.enterPassword(passwordAdd);

	}

	@When("User click on the Login button")
	public void user_click_on_the_login_button() {
		loginPg.clickOnLoginButton();
	}

	
	@Then("Page Title should be {string}")
	public void page_title_should_be(String expectedTitle) {
		String actualTitle = loginPg.getPageTitle();

		assertEquals(actualTitle, expectedTitle);
	}

	@Then("Go To Account button")
	public void go_to_account_button() {
		loginPg.goToAccountButton();
	}

	@When("User click on Log out button")
	public void user_click_on_log_out_button() {
		loginPg.clickOnLogoutButton();
	}

	@Then("Page Title before login should {string}")
	public void page_title_before_login_should(String expectedTitle) {
		String actualTitle = loginPg.getPageTitle();

		assertEquals(actualTitle, expectedTitle);
	}

	@Then("close browser")
	public void close_browser() {
		driver.quit();
	}

//	////////////////// Apparel Order Checkout //////////////////////
	
	@When("Goto Apparel & Accessories Section")
	public void goto_apparel_accessories_section() {
	    apparelPg.goToApparelSection();
	}

	@When("Select T-shirts section")
	public void select_t_shirts_section() {
		apparelPg.goToTshirtSection();
		
	}

	@When("Select the T-shirt")
	public void select_the_t_shirt() {
	   apparelPg.selectTshirt();
	}
	
	@Then("T Shirt Page Title should be {string}")
	public void t_shirt_page_title_should_be(String expectedTitle) {
		String actualTitle = apparelPg.getTshirtPageTitle();

		assertEquals(actualTitle, expectedTitle);
	}

	@When("Select the color of Shirt White")
	public void select_the_color_of_shirt_white() {
	   apparelPg.selectTshirtColor();
	}

	@When("Select the Medium size of Shirt")
	public void select_the_medium_size_of_shirt() {
		apparelPg.selectTshirtSize();
	}

	@When("Select the Quantity {string}")
	public void select_the_quantity(String string) {
		apparelPg.selectQuantity();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

//	@Then("Validate the total price shall be {string}")
//	public void validate_the_total_price_shall_be(String expectedPrice) {
//		String actualPrice = apparelPg.getPrice();
//		assertEquals(actualPrice, expectedPrice);
//	}

	@Then("Click on the Add to Cart")
	public void click_on_the_add_to_cart() {
		 apparelPg.additemsToCart();
	}

//	@Then("Check the Total Price")
//	public void check_the_total_price(String expectedTotalPrice) {
//		String actualTotalPrice=apparelPg.getPriceShoppingCartPg();
//		assertEquals(actualTotalPrice, expectedTotalPrice);
//	}
	@And("Page title should be {string}")
	public void shopping_cart_page_title_(String expectedTitle) {
		String actualTitle= apparelPg.getShoppingCartPageTitle();
		assertEquals(actualTitle, expectedTitle);
	}

	@Then("Click on Checkout button")
	public void click_on_checkout_button() {
		 apparelPg.checkoutBtn();
	}

//	@When("Check the Order number")
//	public void check_the_order_number() {
//		apparelPg.orderNum();
//	}
	@Then("Validate the checkout text {string}")
	public void validate_the_order_checkout_text(String expectedText) {
		String actualText= apparelPg.orderconfimationtextCheck();
		assertEquals(actualText,expectedText);

	}

	@Then("Click on the confirm button")
	public void click_on_the_confirm_button() {
	    apparelPg.orderConfirmation();
	}
	
//	@Then("Validate the Order confirmation text {string}")
//	public void validate_the_order_confimation_text(String expectedText) {
//		String actualText= apparelPg.orderPlacedText();
//		assertEquals(actualText,expectedText);
//	}

	
	@And("Validate the Page Title should be {string}")
	public void order_confirmation_page_title_(String expectedTitle) {
		String actualTitle= apparelPg.orderConfirmationPageTitle();
		assertEquals(actualTitle, expectedTitle);
	
	}
	
	@And("closing browser")
	public void closing_browser_After_Apparel_Checkout() {
		driver.quit();
	}
	
	
//	////////////////// Makeup Order Checkout //////////////////////
	
	
	@When("Click on Makeup Section")
	public void click_on_makeup_section() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	   makeupPg.goToMakeup();
	}

	@When("Click on Face")
	public void click_on_face() {
	   makeupPg.goToFaceSection();
	}

	@Then("Select the Blush Delicate Oil-Free Powder Blush")
	public void select_the_blush_delicate_oil_free_powder_blush() {
	   makeupPg.selectPowderBlush();
	}

	@Then("Select the Blush color Brilliant Berry")
	public void select_the_blush_color_brilliant_berry() {
	 makeupPg.selectBlushColor(); 
	}

	@Then("Add Blush To Cart")
	public void add_blush_to_cart() {
	    makeupPg.blushAddToCart();
	}

	@Then("Click on Confirm button")
	public void click_on_confirm_button() {
	    makeupPg.clickOnConfirmBtn();
	}
	
	
	@Then("Order Page Title should be {string}")
	public void order_page_title_should_be(String expectedTitle) {
		String actualTitle= apparelPg.orderConfirmationPageTitle();
		assertEquals(actualTitle, expectedTitle);
		
	}

	@Then("Close Browser")
	public void close_browser_After_Facewash_Checkout() {
	    driver.quit();
	}

	
	
	@When("Click on Fragrance Section")
	public void click_on_fragrance_section() {
	    fragrancePg.goToFragrance();
	}
	@When("Click on Mens Category")
	public void click_on_mens_category() {
	    fragrancePg.goToMensSection();
	}
	@Then("Select the perfume Armani Code Sport")
	public void select_the_perfume_armani_code_sport() {
	   fragrancePg.selectPerfume();
	}
	@Then("Add Armani Code Sport To Cart")
	public void add_armani_code_sport_to_cart() {
	    fragrancePg.perfumeAddToCart();
	}
	
}