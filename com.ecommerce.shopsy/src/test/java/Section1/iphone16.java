package Section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iphone16 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class = 'Pke_EE']")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		WebElement listPage = driver.findElement(By.xpath("//span[@class='BUOuZu']"));
		if(listPage.isDisplayed())
		{
			System.out.println("Product list page displayed");
		} 
	    else
	    {
			System.out.println("Page not displayed");
		}
		List<WebElement> ele = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		for(WebElement e : ele)
		{
			System.out.println(e.getText());
		}

	}
}	

