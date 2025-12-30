package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMLoginKeysEnum {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
    	WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
    	Thread.sleep(2000);
    	username.sendKeys("Admin", Keys.TAB,"admin123",Keys.ENTER);

    	//WebElement ExpectedDashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
//    	
//    	if(ExpectedDashboard.isDisplayed())
//    	{
//    		System.out.println("Displayed");
//    	}
//    	System.out.println("not displayed");
//    	
	    Thread.sleep(2000);
    	String value= (driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed())?"Dashboard Displayed":"Dashboard not displayed";
    	System.out.println(value);
	}

}
