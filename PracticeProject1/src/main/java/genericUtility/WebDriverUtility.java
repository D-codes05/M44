package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void waitforPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}
	public void switchToFrame(WebDriver driver, String nameorid) {
		driver.switchTo().frame(nameorid);
	}
	public void switchToFrame(WebDriver driver, WebElement Frameelement) {
		driver.switchTo().frame(Frameelement);
	}
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
    public void select(WebElement element, String value) {
    	Select sel = new Select(element);
    	sel.selectByValue(value);
    }
    public void select(String text, WebElement element) {
    	Select sel = new Select(element);
    	sel.selectByVisibleText(text);
    }
    public void switchToAlertAndAccept(WebDriver driver) {
    	driver.switchTo().alert().accept();
    }
    public void switchToAlertandDismiss(WebDriver driver) {
    	driver.switchTo().alert().dismiss();
    }
    public String switchToAlertAndGetText(WebDriver driver) {
    	String text =driver.switchTo().alert().getText();
    	return text;
    }
    public void switchToAlertAndsendKeys(WebDriver driver,String text) {
    	driver.switchTo().alert().sendKeys(text);
    }
    public void mouseHoverOnWebElement(WebDriver driver, WebElement element) {
    	Actions act = new Actions(driver);
    	act.moveToElement(element).perform();
    }
    public void clickOnWebElement(WebDriver driver, WebElement element) {
    	Actions act = new Actions(driver);
    	act.moveToElement(element).click().perform();
    }
    public void doubleClickOnWebElement(WebDriver driver, WebElement element) {
    	Actions act = new Actions(driver);
    	act.doubleClick(element).perform();
    }
    public void rightClickOnWebElement(WebDriver driver, WebElement element) {
    	Actions act = new Actions(driver);
    	act.contextClick(element).perform();
    }
    public void switchToWindow(WebDriver driver) {
    	String parentId = driver.getWindowHandle();
    	Set<String> allwinIds = driver.getWindowHandles();
    	allwinIds.remove(parentId);
    	for(String childId:allwinIds) {
    		driver.switchTo().window(childId);
    	}
    }
   public void takesScreenshot(WebDriver driver,String filename) throws IOException {
	  TakesScreenshot ts = (TakesScreenshot) driver;
	  File temp =  ts.getScreenshotAs(OutputType.FILE);
	  File perm = new File("./errorshot/"+filename+".png");
	  FileHandler.copy(temp, perm);
    }
    public void toScrollBy(WebDriver driver, int x, int y) {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("Window.scrollBy("+x+","+y+")");
    }
    //For normal input fields, I use element.sendKeys().
    //If the element requires focus or advanced user interaction, I use Actions class.”
    
    public void passInput(WebDriver driver, WebElement element, String text) {
    	Actions act = new Actions(driver);
    	act.click(element).sendKeys(text).perform();
    }
    
    
}
