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

public class MouseActionDragAndDrop {

	public static void main(String[] args) throws InterruptedException, IOException {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://demoapps.qspiders.com/ui?scenario=1");
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
    
    Actions act = new Actions(driver);
    
    Thread.sleep(2000);
    WebElement mobileCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
    Thread.sleep(2000);
    WebElement mobileCover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
    Thread.sleep(2000);
    WebElement laptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
    Thread.sleep(2000);
    WebElement laptopCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
    Thread.sleep(2000);
    
    WebElement laptopAccessories = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
    Thread.sleep(2000);
    WebElement mobileAccessories = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
    
    act.dragAndDrop(mobileCover, mobileAccessories).perform();
    Thread.sleep(2000);
    act.dragAndDrop(mobileCharger, mobileAccessories).perform();
    Thread.sleep(2000);
    act.dragAndDrop(laptopCover, laptopAccessories).perform();
    Thread.sleep(2000);
    act.dragAndDrop(laptopCharger, laptopAccessories).perform();
    
    TakesScreenshot ts = (TakesScreenshot) driver;
    Thread.sleep(2000);
    File scr = ts.getScreenshotAs(OutputType.FILE);
    Thread.sleep(2000);
    File dest = new File ("C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\ScreeshotdragAndDrop.png");
    Thread.sleep(2000);
    Files.copy(scr, dest);
    
}
}	