package Section1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisableElements1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		Thread.sleep(2000);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		
		jse.executeScript("document.querySelector(\"#name\").removeAttribute('disabled');");
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Mamatha");
		
		
		jse.executeScript("document.querySelector(\"#email\").removeAttribute('disabled');");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("mamatha@gmail.com");
		
		jse.executeScript("document.querySelector(\"#password\").removeAttribute('disabled');");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("mamatha123");
		
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		

	}

}



