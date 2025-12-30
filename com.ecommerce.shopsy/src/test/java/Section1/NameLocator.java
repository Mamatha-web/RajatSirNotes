package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement nameTextFeild = driver.findElement(By.name("name"));
		nameTextFeild.sendKeys("mamatha");
		
		Thread.sleep(2000);
		WebElement emailTextFeild = driver.findElement(By.name("email"));
		emailTextFeild.sendKeys("mamatha@gmail.com");
		Thread.sleep(2000);
		
		WebElement passwordFeild = driver.findElement(By.name("password"));
		passwordFeild.sendKeys("mamatha@123");
		Thread.sleep(2000);
		passwordFeild.submit();
		
		driver.close();

	}

}
