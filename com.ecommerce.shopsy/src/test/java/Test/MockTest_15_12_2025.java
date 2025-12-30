package Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class MockTest_15_12_2025 {
	static WebDriver driver;

	public static void main(String[] args) throws Throwable {

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		String BrandName1 = getDataFromExcel("brand_products", 1, 0);
		String ProductName1 = getDataFromExcel("brand_products", 1, 1);
		String BrandName2 = getDataFromExcel("brand_products", 2, 0);
		String ProductName2 = getDataFromExcel("brand_products", 2, 1);
		String BrandName3 = getDataFromExcel("brand_products", 3, 0);
		String ProductName3 = getDataFromExcel("brand_products", 3, 1);

		// ================1st product
		driver.findElement(By.className("lNPl8b")).sendKeys(BrandName1, Keys.ENTER);
		WebElement product1 = driver.findElement(By.xpath("//a[contains(text(),'" + ProductName1 + "')]"));
		product1.click();
		Thread.sleep(2000);
		switchToWindow(ProductName1);
		WebElement P1D = driver.findElement(By.xpath("//span[@class='LMizgS']"));
		String Product1Description = P1D.getText();
		writeDataToExcel("brand_products", 1, 3, Product1Description);
		WebElement price1 = driver.findElement(By.xpath("//div[@class='hZ3P6w bnqy13']"));
		String product1Price = price1.getText();
		writeDataToExcel("brand_products", 1, 2, product1Price);
		takesScreenshot(BrandName1);
		driver.close();
		switchToWindow(BrandName1);

		// ==================2ndProduct

		driver.navigate().back();
		Thread.sleep(2000);
		driver.findElement(By.className("lNPl8b")).sendKeys(BrandName2, Keys.ENTER);
		WebElement product2 = driver.findElement(By.xpath("//a[contains(text(),'" + ProductName2 + "')]"));
		product2.click();
		Thread.sleep(2000);
		switchToWindow(ProductName2);
		WebElement P2D = driver.findElement(By.xpath("//span[@class='LMizgS']"));
		String Product2Description = P2D.getText();
		writeDataToExcel("brand_products", 2, 3, Product2Description);
		WebElement price2 = driver.findElement(By.xpath("//div[@class='hZ3P6w bnqy13']"));
		String product2Price = price2.getText();
		writeDataToExcel("brand_products", 2, 2, product2Price);
		takesScreenshot(BrandName2);
		driver.close();
		switchToWindow(BrandName2);

		// ==========3rd product

		driver.navigate().back();
		Thread.sleep(2000);
		driver.findElement(By.className("lNPl8b")).sendKeys(BrandName3, Keys.ENTER);
		WebElement product3 = driver.findElement(By.xpath("//a[contains(text(),'" + ProductName3 + "')]"));
		product3.click();
		Thread.sleep(2000);
		switchToWindow(ProductName3);
		WebElement P3D = driver.findElement(By.xpath("//span[@class='LMizgS']"));
		String Product3Description = P3D.getText();
		writeDataToExcel("brand_products", 3, 3, Product3Description);
		WebElement price3 = driver.findElement(By.xpath("//div[@class='hZ3P6w bnqy13']"));
		String product3Price = price3.getText();
		writeDataToExcel("brand_products", 3, 2, product3Price);
		takesScreenshot(BrandName3);
		driver.close();
		switchToWindow(BrandName3);

	}

	public static String getDataFromExcel(String sheetName, int rowNum, int celNum) throws Throwable {

		FileInputStream fis1 = new FileInputStream(
				"C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Test\\MOCKTEST_15_12_2025.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data;
	}

	public static void writeDataToExcel(String sheetName, int rowNum, int cellNum, String data)
			throws Throwable, Throwable {
		FileInputStream fis2 = new FileInputStream(
				"C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Test\\MOCKTEST_15_12_2025.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).setCellValue(data);

		FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\src\\test\\java\\Test\\MOCKTEST_15_12_2025.xlsx");
		wb.write(fos);
		wb.close();
	}

	public static void takesScreenshot(String productName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(
				"C:\\Users\\Mamat\\eclipse-workspace\\com.ecommerce.shopsy\\screenshot\\" + productName + ".png");
		Files.copy(src, dest);
	}

	public static void switchToWindow(String partialTitle) {
		for (String id : driver.getWindowHandles()) {
			driver.switchTo().window(id);
			String currentPageTitle = driver.getCurrentUrl();
			if (currentPageTitle.contains(partialTitle))
				break;
		}
	}

}
