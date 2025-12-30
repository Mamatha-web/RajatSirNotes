package Section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseDoubleClick {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demoapps.qspiders.com/ui?scenario=1");
    Thread.sleep(2000);
    
    driver.findElement(By.xpath("//section[text()='Button']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[text()='Double Click']")).click();
    Thread.sleep(2000);
    
    Actions act = new Actions(driver);
    
    WebElement no = driver.findElement(By.xpath("//button[text()='No']"));
    Thread.sleep(2000);
    act.doubleClick(no).perform();
    
    driver.close();
	}
}