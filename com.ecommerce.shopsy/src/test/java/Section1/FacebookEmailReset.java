package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookEmailReset {

			public static void main(String[] args) throws InterruptedException {
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				Thread.sleep(2000);
				driver.get("https://www.facebook.com/");
				WebElement emailText = driver.findElement(By.xpath("//input[@type='text']"));
				emailText.sendKeys("Varu");
				WebElement passwordFeild = driver.findElement(By.xpath("//input[@type='password']"));
				passwordFeild.sendKeys("varu@123");
				emailText.clear();
				Thread.sleep(2000);
				emailText.sendKeys("shanu");
				passwordFeild.clear();
				Thread.sleep(2000);
				passwordFeild.sendKeys("shanu@123");
				
                

	}

}
