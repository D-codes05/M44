package interview_importance;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;

public class Practice1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		WebDriver driver = null;
		WebDriverUtility wutil = new WebDriverUtility();
		driver = new ChromeDriver();
		wutil.maximize(driver);
		wutil.waitforPageToLoad(driver);
		driver.get("https://www.flipkart.com/");
		
		ExcelFileUtility eutil = new ExcelFileUtility();
		String campaignName = eutil.togetDataFromExcelFile("Campaign", 1, 0);
		String targetSize = eutil.togetDataFromExcelFile("Campaign", 1, 1);
		System.out.println(campaignName);
		System.out.println(targetSize);
		String productName = eutil.togetDataFromExcelFile("Product", 1, 0);
        String price = eutil.togetDataFromExcelFile("Product", 1, 1);
        System.out.println(productName);
        System.out.println(price);
	}

}
