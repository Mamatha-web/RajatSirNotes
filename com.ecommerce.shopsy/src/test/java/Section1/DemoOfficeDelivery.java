package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoOfficeDelivery {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text() ='Radio Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Upi']")).click();
		driver.findElement(By.xpath("//input[@value='office']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		WebElement message = driver.findElement(By.xpath("//div[text()='✅ Successfully Submitted']"));
		Thread.sleep(2000);
		if(message.isDisplayed())
		{
			System.out.println("Message is displayed");
		}
		else
		{
			System.out.println("Message is not displayed");
		}
		System.out.println(message.getText());
		
		
		
		
		

	}

}
