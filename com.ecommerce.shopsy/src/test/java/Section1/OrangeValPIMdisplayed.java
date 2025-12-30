package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OrangeValPIMdisplayed {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		
		WebElement userName = driver.findElement(By.xpath("//input[@name='username']"));
		Thread.sleep(2000);
		userName.sendKeys("Admin",Keys.TAB, "admin123", Keys.ENTER);
		
		
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		
		Thread.sleep(2000);
		WebElement pimEle = driver.findElement(By.xpath("//h6[text()='PIM']"));

		Thread.sleep(2000);
		if(pimEle.isDisplayed())
		{
			System.out.println("PIM page Displayed");
		}
		else
		{
			System.out.println("PIM page not displayed");
		}
		
		
		

	}

}
