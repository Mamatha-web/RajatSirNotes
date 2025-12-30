package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_003 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");

		driver.findElement(By.xpath("//a[text()=' Signup / Login']")).click();
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("mamathas2424@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Mamatha@dream17");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		WebElement message = driver.findElement(By.xpath("//p[text()='Your email or password is incorrect!']"));
		if(message.isDisplayed())
		{
			System.out.println("error 'Your email or password is incorrect!' is visible");
		}
		else
		{
			System.out.println("error 'Your email or password is incorrect!' is invisible");
		}

	}

}
