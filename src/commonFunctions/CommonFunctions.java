package commonFunctions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommonFunctions {
	
	
	public static WebDriver driver;
	public static String chromedriver = "E:\\Project\\Workspace\\Omnify_Project\\Driver\\chromedriver.exe";
	public static String OrangeHRM_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	public void launchURL() throws Exception{
		try{
						
			System.setProperty("webdriver.chrome.driver",chromedriver);
			driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			driver.get(OrangeHRM_URL);
			System.out.println("URL launched");
			Thread.sleep(10000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void highlightElement(WebElement xpath) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.background='yellow';", xpath);
    }
	
	public static void scrollScreentoElement(WebElement xpath) {
        
        try {
        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", xpath);
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
        
   
	}
}
