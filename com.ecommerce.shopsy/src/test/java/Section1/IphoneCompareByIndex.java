package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IphoneCompareByIndex {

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
		driver.findElement(By.xpath("(//span[text()= 'Add to Compare'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[text()= 'Add to Compare'])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[text()= 'Add to Compare'])[5]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[text()= 'Add to Compare'])[24]")).click();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//span[text() = 'Next']")).click();
		driver.findElement(By.xpath("(//span[text()= 'Add to Compare'])[6]")).click();
		Thread.sleep(2000);
		
		WebElement warningMessage = driver.findElement(By.xpath( "//div[@class='eIDgeN']")) ;
		
		Thread.sleep(2000);
		
		if(warningMessage.isDisplayed()) {
			System.out.println("Message displayed :");
		}
		else {
			System.out.println("Message not displayed : ");
		}
		Thread.sleep(2000);
		System.out.println(warningMessage.getText());
		

	}

}
