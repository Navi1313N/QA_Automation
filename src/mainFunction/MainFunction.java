package mainFunction;
import Locators.LoginLocators;
import commonFunctions.CommonFunctions;
import pageFunctions.LoginPageFunctions;
import pageFunctions.PIMpageFunctions;


public class MainFunction extends CommonFunctions{
	
	public static LoginPageFunctions Fun = new LoginPageFunctions();
	public static CommonFunctions Com = new CommonFunctions();
	public static LoginLocators Obj = new LoginLocators();
	public static PIMpageFunctions Fun2 = new PIMpageFunctions();
	
	public static void main(String[] args) throws Exception  {
	try {
			Com.launchURL();			
			Fun.EnterUserID("Admin");
			Fun.Enterpwd("admin123");
			Fun.ClickLogin();
			Fun2.Hover_ClickPIMmenu();
			Fun2.ClickAddButton();
			Fun2.EnterEmp1Details("Luis", "zen", "Mark");
			Fun2.ClickAddEmpTab();
			Fun2.EnterEmp2Details("george", "", "Mathy");
			Fun2.ClickAddEmpTab();
			Fun2.EnterEmp3Details("orange", "HRM", "CEO");			
			Fun2.ClickEmpList(); 
			Fun2.findEmployeeByName("Luis zen");	 
			Fun2.ClickProfileDropDown();
			Fun2.ClickLogout();
			driver.quit();			
			}catch(Exception e) {
					
				
			}
		}
	
	
}
	

