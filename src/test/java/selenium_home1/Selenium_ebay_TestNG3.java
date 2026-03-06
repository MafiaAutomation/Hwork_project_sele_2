package selenium_home1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ebay_TestNG3 {

	@Test
	public void Mollik() throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.ebay.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
	}
	
}
