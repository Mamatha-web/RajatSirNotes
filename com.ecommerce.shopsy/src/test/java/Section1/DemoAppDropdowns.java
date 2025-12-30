package Section1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoAppDropdowns {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text() = 'Dropdown']")).click();
		Thread.sleep(2000);
		
		WebElement countryCodeEle =driver.findElement(By.xpath("//select[@id='country_code']"));
		Select codeEle = new Select(countryCodeEle);
        codeEle.selectByIndex(3); 
        Thread.sleep(2000);
        
        WebElement countryName = driver.findElement(By.xpath("//select[@id='select3']"));
        Select countryEle = new Select(countryName);
        countryEle.selectByValue("India"); 
        Thread.sleep(2000);
        
        WebElement stateName = driver.findElement(By.xpath("//select[@id='select5']"));
		Select state = new Select(stateName);
        state.selectByVisibleText("Odisha"); 
        
        List<WebElement> allStates = state.getOptions();
        ArrayList<String> options = new ArrayList<String>();
        
        for(WebElement opt: allStates) {
        	options.add(opt.getText());
        }
        Collections.sort(options);
        System.out.println(options.size());
        System.out.println(options.get(5));
	}

}
