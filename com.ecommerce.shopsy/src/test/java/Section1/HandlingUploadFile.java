package Section1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingUploadFile {

	public static void main(String[] args) throws AWTException, InterruptedException {
    WebDriver driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.manage().window().maximize();
    driver.get("https://demoapps.qspiders.com/ui?scenario=1");
    driver.findElement(By.xpath("//section[text()='Popups']")).click();
    driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
    driver.findElement(By.xpath("//a[text()='Custom Button']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//input[@placeholder='What is your name?']")).sendKeys("Mamatha S", Keys.TAB, "mamathas2424@gmail.com", Keys.TAB ,"mamatha@123" ,Keys.TAB, "9731779385" , Keys.ENTER);
   
    WebElement location = driver.findElement(By.xpath("//select[@name='location']"));
   Select city = new Select(location);
   city.selectByVisibleText("Bangalore");
   
   StringSelection path = new StringSelection("C:\\Users\\Mamat\\OneDrive\\Desktop\\Documents\\Mamatha_Resume_Automation_Engineer.docx");
   Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path,null);
   driver.findElement(By.xpath("//div[text()='Upload File']")).click();
   
   Thread.sleep(2000);
   
   Robot r = new Robot();
   
   r.keyPress(KeyEvent.VK_CONTROL);
   r.keyPress(KeyEvent.VK_V);
   r.keyRelease(KeyEvent.VK_V);
   r.keyRelease(KeyEvent.VK_CONTROL);
   
   Thread.sleep(2000);
   r.keyPress(KeyEvent.VK_ENTER);
   r.keyRelease(KeyEvent.VK_ENTER);
   
   
    }

}
