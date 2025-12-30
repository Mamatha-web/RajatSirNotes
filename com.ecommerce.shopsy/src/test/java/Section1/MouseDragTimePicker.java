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

public class MouseDragTimePicker {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//section[text()='Time Picker']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//a[text()='Time Picker Clock']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//input[@id=':r3:']")).click();
	    
	    Actions act = new Actions(driver);
	    
	    WebElement twelve = driver.findElement(By.xpath("//span[text()='12']"));
	    Thread.sleep(2000);
	    WebElement four = driver.findElement(By.xpath("//span[text()='4']"));
	    
	    act.dragAndDrop(twelve, four).perform();
	    
	    WebElement zero = driver.findElement(By.xpath("//div[@class='MuiClockPointer-thumb css-118whkv']"));
	    WebElement fourty = driver.findElement(By.xpath("//span[text()='40']"));
	    Thread.sleep(2000);
	    act.dragAndDrop(zero, fourty).perform();
	    Thread.sleep(2000);
	    
	    driver.findElement(By.xpath("//span[text()='PM']")).click();
	    
	    TakesScreenshot ts = (TakesScreenshot) driver ;
	    File src = ts.getScreenshotAs(OutputType.FILE);
	    File dest = new File("C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Screeshot\\clock.png");
        Files.copy(src, dest);		
	}

}
