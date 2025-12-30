package Section1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PractionSection2 {

	public static void main(String[] args) throws InterruptedException {
		
		String url = "https://www.flipkart.com/";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		Thread.sleep(2000);
		driver.get(url);
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Redmi");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		String pageTitle = "Showing 1 – 24 of 1,003 results for  ";
		
		List<WebElement> allProduct = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		
		for(WebElement product : allProduct) {
		}
		String actualPage = driver.getPageSource();
		
		Thread.sleep(2000);
		
		if(pageTitle.contains(actualPage))
		{
			
			System.out.println("page displayed");
		}
		else {
			System.out.print("page not Displayed");
		}
	
	}

}
