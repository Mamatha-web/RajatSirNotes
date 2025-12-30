package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://www.amazon.in/TIMEX-Analog-Watch-Stainless-Bracelet/dp/B0F9YQ9X2P/ref=sr_1_1_sspa?crid=1YFI2PLR4YOOM&dib=eyJ2IjoiMSJ9.YOy0ff4H_SI8vrIhHXj8MMrWMVkuBvr_PEai4i5pTPaK8edctYlblb2DiCFTvTsb7fCzK-7ghDa3O0OGi1GyC5phsV29bp9_XzIkWguyGrsiXMhNyqaJN3ZRvyEtl-hQOwUu3nzYqvB8jfKt5R-oIco4MYrMjjNKoO9lggzWaznzahu1PLjFr6TYyuCKSSSja9zOyqnp3FlOUVYvs92SvV_Y4Y9O4esZQni_HmLR07c1G4DO_shYwlH1okIFC_EvXt6qO2ugGQKvaDz3gvjWg9aTiWY8MGP5X63jG80Zsoc.DL6zKkzhL6IwfQXmGlLQlvu1T0sW0l9ecLwrSNJedPM&dib_tag=se&keywords=titan%2Braga%2Bladies%2Bwatches%2Bfor%2Bwomen&nsdOptOutParam=true&qid=1762516930&refinements=p_123%3A222214%7C488552%7C7225739&rnid=91049095031&sprefix=Titan%2Caps%2C197&sr=8-1-spons&sp_csd=d2lkZ2V0TmFtZT1zcF9hdGY&th=1");
		WebElement ele = driver.findElement(By.xpath("(//div[@class='a-section'])[8]"));
		
		System.out.println(ele.getText());
	

	}

}
