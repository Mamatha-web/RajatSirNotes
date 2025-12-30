package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseRightClickDemoApp {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demoapps.qspiders.com/ui?scenario=1");
    Thread.sleep(2000);
    
    driver.findElement(By.xpath("//section[text()='Button']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[text()='Right Click']")).click();
    Thread.sleep(2000);
    
	Actions act = new Actions (driver);
	
    WebElement rc = driver.findElement(By.xpath("//button[text()='Right Click']"));
	act.contextClick(rc).perform();
	Thread.sleep(2000);
	
	WebElement yesValue = driver.findElement(By.xpath("//div[text()='Yes']"));
	act.click(yesValue).perform();
	Thread.sleep(2000);
	
	WebElement yesMessage = driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
	if(yesMessage.isDisplayed())
			{
		System.out.println("Message displayed");
	}
	else {
		System.out.println("not displayed");
	}
		
	Thread.sleep(2000);
    }

}
