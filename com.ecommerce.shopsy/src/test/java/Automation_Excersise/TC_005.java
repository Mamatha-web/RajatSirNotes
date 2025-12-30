package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_005 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");

		driver.findElement(By.xpath("//a[text()=' Signup / Login']")).click();

		WebElement actualUserTitle = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
		if (actualUserTitle.isDisplayed()) {

			System.out.println("New User signup visible");
		} else {
			System.out.println("New User signup not visible");
		}

		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Mamatha");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("mamathas2424@gmail.com");
		driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

		WebElement alreadyExist = driver.findElement(By.xpath("//p[text()='Email Address already exist!']"));
		if(alreadyExist.isDisplayed()) {
			System.out.println("error 'Email Address already exist!' is visible");
		}
		else {
		System.out.println("error 'Email Address already exist!' is invisible");
		}		
	}

}
