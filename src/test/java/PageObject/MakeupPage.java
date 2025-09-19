package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class MakeupPage {

	WebDriver ldriver;
	 
	 public MakeupPage(WebDriver rDriver)
		{
			ldriver=rDriver;
			PageFactory.initElements(rDriver, this);
}
	 
	 
	 @FindBy(xpath="//section[@id='categorymenu']/nav/ul/li[3]")
	 WebElement makeup_section;
	 
	 
	 @FindBy(xpath="//a[normalize-space()='Face']")
	 WebElement face_section;
	 
	 @FindBy(xpath="//a[@title='Delicate Oil-Free Powder Blush']")
	 WebElement powder_blush;
	 
	 @FindBy(xpath="//select[@id='option304']")
	 WebElement blush_color;
	 
	 @FindBy(xpath="//input[@id='product_quantity']")
	 WebElement blush_quantity;
	 
	 @FindBy(xpath="//a[normalize-space()='Add to Cart']")
	 WebElement blush_add_to_cart;
	 
	 @FindBy(xpath="//a[@id='cart_checkout1']")
	 WebElement blush_checkout_btn;
	 
	 @FindBy(xpath="//button[@id='checkout_btn']")
	 WebElement blush_confirm_order;
	 
	 @FindBy(xpath="//span[@class='maintext']")
	 WebElement order_placed_text;
	 
	 
	 
	 public void goToMakeup() {
		 
		makeup_section.click();
	 }
	 
	 public void goToFaceSection() {
		 
		 face_section.click();
	 }
	 
	 public void selectPowderBlush() {
		 powder_blush.click();
	 }
	 
	 public void selectBlushColor() {
		 
		 Select selBlush_color = new Select(blush_color);
		 
		 selBlush_color.selectByValue("614");
	 }
	 
	 public void select_quantity() {
		 
		 blush_quantity.clear();
		 blush_quantity.sendKeys("2");
	 }
	 
	 public void blushAddToCart() {
		 blush_add_to_cart.click();
	 }
	 
	 public void clickOnCheckoutBtn() {
		
		 blush_checkout_btn.click();
	 }
	
	 public void clickOnConfirmBtn() {
		 blush_confirm_order.click();
	 }
	 


	 
}
