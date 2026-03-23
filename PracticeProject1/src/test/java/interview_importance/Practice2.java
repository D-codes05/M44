package interview_importance;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.WebDriverUtility;
import pom.LoginPage;

public class Practice2 {

	public static void main(String[] args) {
		WebDriver driver = null;
		WebDriverUtility wutil = new WebDriverUtility();
		driver = new ChromeDriver();
		wutil.maximize(driver);
		wutil.waitforPageToLoad(driver);
		driver.get("http://49.249.28.218:8098/");
		
		LoginPage lp = new LoginPage(driver);
		 lp.getUN().sendKeys("rmgyantra");
		 lp.getPWD().sendKeys("rmgy@9999");
		 lp.getLoginBtn().click();
		 
	}

}
