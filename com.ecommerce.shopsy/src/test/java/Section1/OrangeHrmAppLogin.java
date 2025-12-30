package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHrmAppLogin {

	public static void main(String[] args) throws InterruptedException {
		
		String expectedPage = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		WebElement userName = driver.findElement(By.cssSelector("input[name='username']"));
		Thread.sleep(2000);
		userName.sendKeys("Admin");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.cssSelector("input[type='password']"));
		Thread.sleep(2000);
		password.sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(2000);
		
		String actualPage = driver.getCurrentUrl();
		
		if(actualPage.equals(expectedPage))
			System.out.println("page dispalyed");
		else
			System.out.println("page not displayed");
		Thread.sleep(2000);
		driver.close();
        
	}

}
