package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver ldriver;

	public LoginPage(WebDriver rDriver) {
		ldriver = rDriver;
		PageFactory.initElements(rDriver, this);

	}

	@FindBy(xpath = "//input[@id='loginFrm_loginname']")
	WebElement email;

	@FindBy(xpath = "//input[@id='loginFrm_password']")
	WebElement password;

	@FindBy(xpath = "//button[@title='Login']")
	WebElement login;

	@FindBy(xpath = "//ul[@id='main_menu_top']//li[@data-id='menu_account']")
	WebElement account;

	@FindBy(xpath = "//ul[@class='nav navbar-nav main_menu']//.//li[@data-id='menu_logout']")
	WebElement logout;

	public void enterEmail(String emailAdd) {
		email.clear();
		email.sendKeys(emailAdd);
	}

	public void enterPassword(String passwordAdd) {
		password.clear();
		password.sendKeys(passwordAdd);
	}

	public void clickOnLoginButton() {
		login.click();
	}

	public String getPageTitle() {
		return ldriver.getTitle();
	}

	public void goToAccountButton() {
		Actions actions = new Actions(ldriver);
		actions.moveToElement(account).perform();
	}

	public void clickOnLogoutButton() {
		logout.click();
	}

}
