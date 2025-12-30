package BasicSeleniumPractice;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class TakeScreenShot {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("(//*[local-name()='svg'])[1]")).click();
		Thread.sleep(2000);
		
		//WebPage Screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Screeshot\\Ornge.png");
		Files.copy(src, dest);
		
		WebElement ele = driver.findElement(By.xpath("//div[contains(@class,'oxd-sheet')]"));
		
		//WebElement SCreenshot
		File srcfile  = ele.getScreenshotAs(OutputType.FILE);
		File destfile = new File("C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Screeshot\\Ornge2.png");
		Files.copy(srcfile, destfile);
	}

}
