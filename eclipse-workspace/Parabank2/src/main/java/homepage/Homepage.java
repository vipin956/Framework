package homepage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
		
		@FindBy(xpath = "//a[contains(normalize-space(.),'Register')]") 
		private WebElement registerlnk;
		
		@FindBy(id ="customer.firstName")
		private WebElement firstnameInput;
		
		@FindBy(id="customer.lastName")
		private WebElement lastNameInput;
		
		@FindBy(id="customer.address.street")
		private WebElement addressInput;
		
		@FindBy(xpath="//*[contains(@id,'customer.address.city')]")
		private WebElement cityInput;
		
		@FindBy(id="customer.address.state")
		private WebElement stateInput;
		
		@FindBy(id="customer.address.zipCode")
		private WebElement customerzipCode;
		
		@FindBy(id="customer.ssn")
		private WebElement ssnInput ;
		
		@FindBy(xpath="//input[@id='customer.username' and @name='customer.username']")
		private WebElement usernameInput;
		
		@FindBy(id="customer.password")
		private WebElement passwordInput ;
		
		@FindBy(id="repeatedPassword")
		private WebElement confirmpasswordInput;
		
		@FindBy(xpath = "//*[contains(@type,'submit') and @value='Register']")
		private WebElement RegisterSubmitBtn;
		
		@FindBy(xpath = "//a[contains(normalize-space(),'Log Out')]")
		private WebElement LogoutBtn;
		
		@FindBy(xpath="//*[contains(@class,'login')]//*[@name='username']")
		private WebElement loginUserNameInput;
		
		@FindBy(xpath="//*[contains(@class,'login')]//*[@name='password']")
		private WebElement loginpasswordInput;
		
		@FindBy(xpath="//*[contains(@class,'login')]//*[@value='Log In']")
		private WebElement loginBtn;
		
		@FindBy(xpath = "//span[contains(normalize-space(.),'This username already exists.')]")
		private WebElement UsernameExistsTxt;
		
		@FindBy(xpath = "//p[contains(normalize-space(.),'Your account was created successfully. You are now logged in.')]")
		private WebElement AccountCreatedTxt;
		
		public Homepage(WebDriver driver) {
			PageFactory.initElements(driver,this);
		}

		public WebElement getRegisterlnk() {
			return registerlnk;
		}

		public WebElement getFirstnameInput() {
			return firstnameInput;
		}

		public WebElement getLastNameInput() {
			return lastNameInput;
		}

		public WebElement getAddressInput() {
			return addressInput;
		}

		public WebElement getCityInput() {
			return cityInput;
		}

		public WebElement getStateInput() {
			return stateInput;
		}

		public WebElement getCustomerzipCode() {
			return customerzipCode;
		}

		public WebElement getSsnInput() {
			return ssnInput;
		}

		public WebElement getUsernameInput() {
			return usernameInput;
		}

		public WebElement getPasswordInput() {
			return passwordInput;
		}

		public WebElement getConfirmpasswordInput() {
			return confirmpasswordInput;
		}

		public WebElement getRegisterSubmitBtn() {
			return RegisterSubmitBtn;
		}

		public WebElement getLogoutBtn() {
			return LogoutBtn;
		}

		public WebElement getLoginUserNameInput() {
			return loginUserNameInput;
		}

		public WebElement getLoginpasswordInput() {
			return loginpasswordInput;
		}

		public WebElement getLoginBtn() {
			return loginBtn;
		}

		public WebElement getUsernameExistsTxt() {
			return UsernameExistsTxt;
		}

		public WebElement getAccountCreatedTxt() {
			return AccountCreatedTxt;
		}
		
		
		
	

}
