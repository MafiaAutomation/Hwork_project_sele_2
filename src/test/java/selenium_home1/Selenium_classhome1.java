package selenium_home1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Selenium_classhome1 {

	public static void main(String[] args) throws InterruptedException {
		
		//-1)sep-up the system
	    System.setProperty("webDriver.chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		
	    //-2)create webDriver object
	    WebDriver driver= new ChromeDriver();
		
	    //-3)use get()method to open a website
		
		driver.get("https://www.bankofamerica.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		driver.findElement(By.id("onlineId1")).sendKeys("MafiaRahman25");
		driver.findElement(By.id("passcode1")).sendKeys("N@8haarr");
		driver.findElement(By.xpath("//a[@id='NAV_BUSINESS_ADVANTAGE']")).click();
		driver.findElement(By.xpath("//a[@href='/smallbusiness']")).click();
		
		//h2[@style='font-size: 32px;']
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Log In']")).click();
		
		Thread.sleep(5000);
		//driver.close();
	}

}
