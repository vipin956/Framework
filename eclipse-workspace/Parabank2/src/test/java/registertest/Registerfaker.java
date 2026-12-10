package registertest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.github.javafaker.Faker;

import generic_Utility.File_utility;
import homepage.Homepage;

public class Registerfaker {

	public static void main(String[] args) {
		
		//calling the excel
		
		String[][] data = File_utility.getMultirowExcel("homePage");
		String url = data[0][0];
		System.out.println(url);
		
		WebDriver driver = new ChromeDriver();
		Homepage hp = new Homepage(driver);
		Faker fake = new Faker();
		String cellpass = fake.phoneNumber().cellPhone();
		
		
		driver.get(url);
		hp.getRegisterlnk().click();
		hp.getFirstnameInput().sendKeys(fake.name().firstName());
		hp.getLastNameInput().sendKeys(fake.name().lastName());
		hp.getAddressInput().sendKeys(fake.address().streetName());
		hp.getCityInput().sendKeys(fake.address().city());
		hp.getStateInput().sendKeys(fake.address().state());
		hp.getCustomerzipCode().sendKeys(fake.address().zipCode());
		hp.getSsnInput().sendKeys(fake.address().streetAddressNumber());
		hp.getUsernameInput().sendKeys(fake.name().username());
		
		hp.getPasswordInput().sendKeys(cellpass);
		hp.getConfirmpasswordInput().sendKeys(cellpass);
		hp.getRegisterSubmitBtn().click();

	}

}
