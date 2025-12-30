package Section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iPhoneCompare {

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
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		Thread.sleep(2000);
		List<WebElement> compare = driver.findElements(By.xpath("//span[text()= 'Add to Compare']"));
		
		for (int i = 0 ; i<=compare.size(); i++)
		{
			if(i==0 || i==2 || i==4 || i==compare.size()-1)
			{
				compare.get(i).click();
			}
			
		}
		compare.get(compare.size()-2).click();
		Thread.sleep(2000);
		WebElement warningMessage = driver.findElement(By.xpath("//div[text()='You have already selected 4 products']"));
				
					if(warningMessage.isDisplayed()) 
					{
						System.out.println("Message displayed :");
					}
					else {
						System.out.println("Message not displayed : ");
					}
					Thread.sleep(2000);
					System.out.println(warningMessage.getText());
					
				
			}
				
}


