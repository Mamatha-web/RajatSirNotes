package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iphone16Price {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class = 'Pke_EE']")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		WebElement page = driver.findElement(By.xpath("//span[@class='BUOuZu']"));
		if(page.isDisplayed())
		
				System.out.println("Page Displayed");
		else
			System.out.println("Page not displayed");
		Thread.sleep(2000);
		WebElement productName = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']"));
		Thread.sleep(2000);
		String pn = productName.getText();
		
        WebElement productPrice = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']/../following-sibling::div[@class='col col-5-12 BfVC2z']/div/div/div[@class='Nx9bqj _4b5DiR']"));
        Thread.sleep(2000);
        String pp = productPrice.getText();
     
        System.out.println( pn + "->" +pp);
        
        driver.close();	}

}
