package Automation_Excersise;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_006 {
	
	public static void main(String[] args) throws AWTException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://automationexercise.com/");
		
		driver.findElement(By.xpath("//a[text()=' Contact us']")).click();
		
		WebElement title =driver.findElement(By.xpath("//h2[text()='Get In Touch']"));
		System.out.println(title.isDisplayed()?" 'GET IN TOUCH' is visible":" 'GET IN TOUCH' is invisible");
		
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Mamatha");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("mamathas2424@gmail.com");
		driver.findElement(By.xpath("//input[@name='subject']")).sendKeys("For Testing purpose");
		driver.findElement(By.xpath("//textarea[@placeholder='Your Message Here']")).sendKeys("Iam practicing");
		driver.findElement(By.xpath("//input[@name='submit']")).sendKeys("C:\\Users\\Mamat\\OneDrive\\Desktop\\Manual Project day 1.txt");
		driver.switchTo().alert().accept();
		
		WebElement successMsg = driver.findElement(By.xpath("//div[text()='Success! Your details have been submitted successfully.']"));
		System.out.println(successMsg.isDisplayed()?" success message 'Success! Your details have been submitted successfully.' is visible":"  success message 'Success! Your details have been submitted successfully.' is invisibl");
		
		driver.findElement(By.xpath("//a[text()=' Home']")).click();
		WebElement homePage = driver.findElement(By.xpath("//a[text() =' Home']"));
		System.out.println(homePage.isDisplayed()?"landed to home page successfully":"Home Page invisible");

	}
}

//C:\Users\Mamat\OneDrive\Desktop\Manual Project day 1.txt