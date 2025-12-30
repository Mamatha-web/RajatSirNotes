package Section1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class HandlingScreenshotsClickAndHold {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		//by using xpath
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[text()='Click & Hold']")).click();
		Thread.sleep(1000);
		
		WebElement ele = driver.findElement(By.xpath("//div[@id='circle']"));
		Actions act = new Actions(driver);
		act.clickAndHold(ele).perform();
		Thread.sleep(3000);
		
		//taking Screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\Mamat\\OneDrive\\Desktop\\MOUSE ACTIONS\\demoCircle.png");
		Files.copy(src,dest);
		
	}

}
