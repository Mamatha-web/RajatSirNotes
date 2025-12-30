package Automation_Excersise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_007 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");

		// Home Page
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"Home Page Visible":"Home Page Not visible");

		
		driver.findElement(By.xpath("(//button[text()='Test Cases'])[1]")).click();
		WebElement testCaseTitle = driver.findElement(By.xpath("//b[text()='Test Cases']"));
		System.out.println(testCaseTitle.isDisplayed()?"user is navigated to test cases page successfully":"user unable to navigate testCase Page");

	}

}
