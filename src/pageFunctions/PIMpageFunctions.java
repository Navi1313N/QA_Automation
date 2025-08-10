package pageFunctions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


import Locators.HomePageLocators;
import commonFunctions.CommonFunctions;

public class PIMpageFunctions extends CommonFunctions{
	
	HomePageLocators obj2 = new HomePageLocators();
	CommonFunctions Com = new CommonFunctions();
	
	
    public void Hover_ClickPIMmenu() throws Exception {
		try {
			
			WebElement option = driver.findElement(By.xpath(obj2.PIMmenu));
		    Actions actions = new Actions(driver);
		    actions.moveToElement(option).perform();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath(obj2.PIMmenu)).click();
		    System.out.println("PIM Menu hovered and clicked");
			Thread.sleep(2000);

		} catch (Exception e) {
				e.printStackTrace();
		}
	}
    
	public void ClickAddButton() throws Exception {
		try {

			System.out.println("found add button");
			driver.findElement(By.xpath(obj2.AddEmp)).click();
			System.out.println("Add Button Clicked");
			Thread.sleep(2000);

		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	public void EnterEmp1Details(String Fname, String Mname, String Lname ) throws Exception {
		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpFirstName));
			UserID.sendKeys(Fname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}

		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpMiddleName));
			UserID.sendKeys(Mname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}


		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpLastName));
			UserID.sendKeys(Lname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}


		try {

			driver.findElement(By.xpath(obj2.EmpDataSave)).click();
			System.out.println("Employee details 1 saved");
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void EnterEmp2Details(String Fname, String Mname, String Lname ) throws Exception {
		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpFirstName));
			UserID.sendKeys(Fname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}

		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpMiddleName));
			UserID.sendKeys(Mname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}


		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpLastName));
			UserID.sendKeys(Lname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}



		try {

			driver.findElement(By.xpath(obj2.EmpDataSave)).click();
			System.out.println("Employee details 2 saved");
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void EnterEmp3Details(String Fname, String Mname, String Lname ) throws Exception {
		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpFirstName));
			UserID.sendKeys(Fname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}

		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpMiddleName));
			UserID.sendKeys(Mname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}


		try {

			WebElement UserID = driver.findElement(By.xpath(obj2.EmpLastName));
			UserID.sendKeys(Lname);			
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}



		try {

			driver.findElement(By.xpath(obj2.EmpDataSave)).click();
			System.out.println("Employee details 3 saved");
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public void ClickAddEmpTab() throws Exception {
		try {
			
			driver.findElement(By.xpath(obj2.AddEmpTab)).click();
			System.out.println("Clicked Add Employee Tab");
			Thread.sleep(2000);

		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	public void ClickEmpList() throws Exception {
		try {
			
			driver.findElement(By.xpath(obj2.EmpList)).click();
			System.out.println("Employee List clicked");
			Thread.sleep(2000);

		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	public boolean findEmployeeByName(String employeeName) {
		while (true) {
			List<WebElement> names = driver.findElements(By.xpath("//div[@class='oxd-table-cell oxd-padding-cell']"));
			for (WebElement name : names) {
				if (name.getText().equalsIgnoreCase(employeeName)) {
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));             
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", name);
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
					((JavascriptExecutor) driver).executeScript( "arguments[0].style.background='yellow';", name);
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
					System.out.println("Name Verified");
					return true;
				}
			}

			try {
				WebElement nextBtn = driver.findElement(By.xpath("//i[@class='oxd-icon bi-chevron-right']"));
				if (nextBtn.isEnabled()) {
					CommonFunctions.scrollScreentoElement(nextBtn);
					nextBtn.click();
					Thread.sleep(5000);
				} else {
					break;
				}
			}catch (Exception e) {
				e.printStackTrace();
			}

		}
		System.out.println("Employee not found in any page.");
		return false;

	}
	
	public void ClickProfileDropDown() throws Exception {
		try {
			
			driver.findElement(By.xpath(obj2.ProfileDropDown)).click();
			Thread.sleep(2000);

		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	public void ClickLogout() throws Exception {
		try {
			
			driver.findElement(By.xpath(obj2.LogoutBtn)).click();
			System.out.println("Logout Successful.");
			Thread.sleep(3000);

		} catch (Exception e) {
				e.printStackTrace();
		}
	}
}
