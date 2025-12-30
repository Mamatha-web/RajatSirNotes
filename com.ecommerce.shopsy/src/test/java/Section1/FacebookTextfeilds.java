package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookTextfeilds {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com/");
		WebElement emailText = driver.findElement(By.xpath("//input[@type='text']"));
		WebElement passwordFeild = driver.findElement(By.xpath("//div[@id='passContainer']"));
		Rectangle  ed = emailText.getRect();
		Rectangle  pf = passwordFeild.getRect();
		System.out.println(ed.getX() + " & " + pf.getX());
		
	if( ed.getX() == pf.getX()) {
	 System.out.println("email textfeild  and Password textfield in in same allignment");
	}
	else {
	System.out.println("not in same allignment");
	}	
		//pass value and reset
		

	}

}
