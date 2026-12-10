
package registertest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.chrome.ChromeOptions;
import generic_Utility.File_utility;
import homepage.Homepage;

public class RegisterTest {

    public static void main(String[] args) throws Exception {
    	
    	ChromeOptions options = new ChromeOptions();

    	options.addArguments("--disable-notifications");

    	options.setExperimentalOption("prefs", java.util.Map.of(
    	    "credentials_enable_service", false,
    	    "profile.password_manager_enabled", false
    	    
    	    
    	));
    	ChromeOptions options1 = new ChromeOptions();

    	Map<String, Object> prefs = new HashMap<>();

    	prefs.put("credentials_enable_service", false);
    	prefs.put("profile.password_manager_enabled", false);
    	prefs.put("profile.password_manager_leak_detection", false);

    	options1.setExperimentalOption("prefs", prefs);

    	WebDriver driver = new ChromeDriver(options1);

    	
    	FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
    			.withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(1))
    			.ignoring(NoSuchElementException.class).ignoring(TimeoutException.class);

        String[][] homepageExcelsheet =
                File_utility.getMultirowExcel("homePage");

        String[][] Register_Credentials =
                File_utility.getMultirowExcel("Register_Credentials");

        String url = homepageExcelsheet[0][0];

        Homepage hp = new Homepage(driver);
        Actions act = new Actions(driver);

        for (int i = 0; i < Register_Credentials.length; i++) {

            driver.get(url);
            fluentWait.until(ExpectedConditions.visibilityOf(hp.getRegisterlnk()));
            fluentWait.until(ExpectedConditions.elementToBeClickable(hp.getRegisterlnk()));
            hp.getRegisterlnk().click();

            hp.getFirstnameInput().sendKeys(Register_Credentials[i][0]);
            hp.getLastNameInput().sendKeys(Register_Credentials[i][1]);
            hp.getAddressInput().sendKeys(Register_Credentials[i][2]);
            hp.getCityInput().sendKeys(Register_Credentials[i][3]);
            hp.getStateInput().sendKeys(Register_Credentials[i][4]);
            hp.getCustomerzipCode().sendKeys(Register_Credentials[i][5]);
            hp.getSsnInput().sendKeys(Register_Credentials[i][6]);

            hp.getUsernameInput().sendKeys(Register_Credentials[i][7]);

            String usernameValue =
                    hp.getUsernameInput().getAttribute("value");

            System.out.println(usernameValue);
            
            hp.getPasswordInput().sendKeys(Register_Credentials[i][8]);

            hp.getConfirmpasswordInput().sendKeys(Register_Credentials[i][9]);

            fluentWait.until(ExpectedConditions.elementToBeClickable(hp.getRegisterSubmitBtn()));
            Thread.sleep(2000);
            hp.getRegisterSubmitBtn().click();
            
             
            Thread.sleep(5000);
            if (hp.getUsernameExistsTxt().isDisplayed()==true ) {
            	//
                hp.getLoginUserNameInput().sendKeys(Register_Credentials[i][7]);

                hp.getLoginpasswordInput().sendKeys(Register_Credentials[i][8]);

                hp.getLoginBtn().click();

                fluentWait.until(ExpectedConditions.elementToBeClickable(hp.getLogoutBtn()));

                act.moveToElement(hp.getLogoutBtn()).perform();
                act.scrollToElement(hp.getLogoutBtn()).perform();

                hp.getLogoutBtn().click();
                //

				
			}
            

            else{
                hp.getPasswordInput().sendKeys(Register_Credentials[i][8]);

                hp.getConfirmpasswordInput().sendKeys(Register_Credentials[i][9]);

                fluentWait.until(ExpectedConditions.visibilityOf(hp.getRegisterSubmitBtn()));
                fluentWait.until(ExpectedConditions.elementToBeClickable(hp.getRegisterSubmitBtn()));
                hp.getRegisterSubmitBtn().click();
                act.moveToElement(hp.getRegisterSubmitBtn()).perform();
                Thread.sleep(5000);
                if(hp.getAccountCreatedTxt().isDisplayed()) {
                	hp.getLogoutBtn().click();
                }
                else {
                	System.out.println("Account not created");
                }
                
                
            }
        }

        //driver.quit();
}}