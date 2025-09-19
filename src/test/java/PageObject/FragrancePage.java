package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FragrancePage {
	
	WebDriver ldriver;
	 
	 public FragrancePage(WebDriver rDriver)
		{
			ldriver=rDriver;
			PageFactory.initElements(rDriver, this);
}
	 
	 @FindBy(xpath="//section[@id='categorymenu']/nav/ul/li[5]")
	 WebElement fragrance_section;
	 
	 
	 @FindBy(xpath="//div[@class='mt10 align_center']//a[contains(text(),'Men')]")
	 WebElement mens_category;
	 
	 @FindBy(xpath="//a[@title='Armani Code Sport']")
	 WebElement armani_perfume;
	 
	 @FindBy(xpath="//a[@class='cart']")
	 WebElement armani_perfume_add_to_cart;
	 
	 
	 
	 public void goToFragrance() {
		 
			fragrance_section.click();
		 }
	 
	 public void goToMensSection() {
		 
			mens_category.click();
		 }
	 
	 public void selectPerfume() {
		 
			armani_perfume.click();
		 }
	 
	 public void perfumeAddToCart() {
		 
			armani_perfume_add_to_cart.click();
		 }
	 
}
