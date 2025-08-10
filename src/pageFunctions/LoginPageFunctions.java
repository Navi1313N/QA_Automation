package pageFunctions;

import commonFunctions.CommonFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Locators.LoginLocators;

public class LoginPageFunctions extends CommonFunctions {

	LoginLocators obj = new LoginLocators();
	
	
	public void EnterUserID(String  userName) throws Exception {
		try {
			
			WebElement UserID = driver.findElement(By.xpath(obj.UserName));
			System.out.println("Entering UserID");
			UserID.sendKeys(userName);
			

		} catch (Exception e) {
				e.printStackTrace();
		}
	}

	public void Enterpwd(String password) throws Exception {
		try {
			WebElement Password = driver.findElement(By.xpath(obj.Password));
			System.out.println("Entering password");
			Password.sendKeys(password);

		} catch (Exception e) {

		}
	}

	public void ClickLogin() throws Exception {
		try {
			driver.findElement(By.xpath(obj.loginButton)).click();
			Thread.sleep(5000);
			System.out.println("Logged in Successfully");

		} catch (Exception e) {

		}
	}

}
