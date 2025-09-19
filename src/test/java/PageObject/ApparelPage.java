package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ApparelPage {
	
	 WebDriver ldriver;
	 
	 public ApparelPage(WebDriver rDriver)
		{
			ldriver=rDriver;
			PageFactory.initElements(rDriver, this);
}
	 
	 @FindBy(xpath="//a[text()='  Apparel & accessories']")
	 WebElement apparel_section;
	 
	 @FindBy(xpath="//a[text()='    T-shirts']")
	 WebElement tshirt_section;
	 
	 @FindBy(xpath="//div[@class='col-md-3 col-sm-6 col-xs-12'][3]//a[contains(text(),'Designer Men Casual Forma')]")
	 WebElement tshirt_item;
	 
	 @FindBy(xpath="//select[@id='option350']")
	 WebElement tshirt_color;
	 
	 @FindBy(xpath="//select[@id='option351']")
	 WebElement tshirt_size;
	 
	 @FindBy(xpath="//input[@id='product_quantity']")
	 WebElement tshirt_quantity;
	 
	 @FindBy(xpath="//span[@class='total-price']")
	 WebElement price;
	 
	 @FindBy(xpath="//a[@class='cart']")
	 WebElement addToCart;
	 
	 @FindBy(xpath="//span[@class='extra bold totalamout']")
	 WebElement total_price;
	 
	 @FindBy(xpath="//a[@id='cart_checkout2']")
	 WebElement checkout;
	 
	 @FindBy(xpath="//button[@onclick='confirmSubmit();']")
	 WebElement confirm_order;
	 
	 @FindBy(xpath="//[@id='maincontainer']//p[1]")
	 WebElement order_number;
	 
	 @FindBy(xpath="//span[@class='maintext']")
		WebElement confirmText;
	 
	@FindBy(xpath="//span[@class='maintext']")
	WebElement order_placed_Text;
	
	 
	 public void goToApparelSection() {
		 Actions actions = new Actions(ldriver);
	     actions.moveToElement(apparel_section).perform();
	}
	 public String getApparelSectionPageTitle() {
	        return ldriver.getTitle();
	    }
	 public void goToTshirtSection() {
		 tshirt_section.click(); 
	 }
	 
	 public String getTshirtPageTitle() {
	        return ldriver.getTitle();
	    }
	 
	 public void selectTshirt() {
		  tshirt_item.click();
	 }
	 
	
	 public void selectTshirtColor() {
		 Select select = new Select( tshirt_color);
	        select.selectByValue("775");
		 
	 }
	 
     public void selectTshirtSize() {
    	 Select select = new Select( tshirt_size);
    	 select.selectByValue("777");
	 }
	 
	 public void selectQuantity() {
		 tshirt_quantity.clear();
		 tshirt_quantity.sendKeys("2");
	 }
	 
//	public String getPrice() {
//		WebElement price_main = price;
//		return price_main.getText();
//	}
	
	public void additemsToCart() {
		addToCart.click();
	}

	 public String getShoppingCartPageTitle() {
	        return ldriver.getTitle();
	    }
//	 public String getPriceShoppingCartPg() {
//			WebElement price_shoppingcart = total_price;
//			
//			return price_shoppingcart.getText();
//		}
	 
	 public void checkoutBtn() {
		 checkout.click();
	 }
	 
	 
	 public String orderconfimationtextCheck() {
		 WebElement order_confimation_text = confirmText;
		return order_confimation_text.getText();
	 }
	 
	 
	 public void orderConfirmation() {
		 confirm_order.click();
	 }
	 
	 public String orderConfirmationPageTitle() {
	        return ldriver.getTitle();
	    }
		
//		public String orderPlacedText() {
//			 WebElement order_placed_text = order_placed_Text;
//			 return order_placed_text.getText();
//		 }
	 public void  closeBrowser() {
			ldriver.close();
		}
		
		
	 }

