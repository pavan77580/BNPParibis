package baseTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
protected WebDriver driver;
	
@BeforeMethod

public void setUp() {

	String browser="Chrome";
	if(browser.equalsIgnoreCase("Chrome")) {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));}
		else if(browser.equalsIgnoreCase("FireFox")) {
WebDriverManager.firefoxdriver().setup();
	driver=new FirefoxDriver();
			driver.manage().window().maximize();
			driver.get("https://tutorialsninja.com/demo/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			}
		else if(browser.equalsIgnoreCase("Edge")) {
			 WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
	driver.manage().window().maximize();
			driver.get("https://tutorialsninja.com/demo/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
				}	
	
	
}
	
	@AfterMethod
	public void  tearDown() {
		System.out.println("pavan is a devotee of hanuman");
		System.out.println("jai shree ram");
		System.out.println("pavan is a devotte of hanuman and gangama");
		System.out.println("pavan is a devotte of lord ganesha");
		driver.quit();
		
		
		
		
		
		
		
		
		
	}
	
	

}
