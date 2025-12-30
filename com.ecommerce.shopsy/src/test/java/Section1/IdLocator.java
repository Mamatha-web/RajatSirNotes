package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class IdLocator {

	public static void main(String[] args) throws InterruptedException {
		RemoteWebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement nameTextFeild = driver.findElement(By.id("name"));
		nameTextFeild.sendKeys("Mamatha");
		Thread.sleep(2000);
		WebElement emailTextFeild = driver.findElement(By.id("email"));
		emailTextFeild.sendKeys("mamatha123@gmail.com");
		Thread.sleep(2000);
		WebElement passwordFeild = driver.findElement(By.id("password"));
		passwordFeild.sendKeys("mamatha123");
		Thread.sleep(2000);
		driver.close();
		
		

	}

}
