package selenium_home1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_classhome3 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		driver.findElement(By.id("email")).sendKeys("suporna@ismat");
		driver.findElement(By.id("pass")).sendKeys("M@thfj09");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@name='login']")).click();
	}

}
