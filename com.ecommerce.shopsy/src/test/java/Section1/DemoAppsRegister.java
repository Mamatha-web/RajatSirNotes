package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppsRegister {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement registerHeading = driver.findElement(By.xpath(("//h1[text()='Register']")));
		Thread.sleep(2000);
		WebElement registerButton = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println(registerHeading.getCssValue("font"));
		System.out.println(registerButton.getCssValue("background-color"));
		
		
     driver.close();
	}

}
