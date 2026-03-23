package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	
	 WebDriver driver;
	 public CampaignPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	 }

	 @FindBy(name="campaignName")
	 private WebElement campaignName;
	 
	 @FindBy(name="campaignStatus")
	 private WebElement campaignStatus;
	 
	 @FindBy(name="targetSize")
	 private WebElement targetSize;
	 
	 @FindBy(name="expectedCloseDate")
	 private WebElement expectedClosedDate;
	 
	 @FindBy(xpath="//button[text()='Create Campaign']")
	 private WebElement createCampaignBtn;
	 
	 public WebElement getCampaignName() {
		 return campaignName;
	 }

	 public WebElement getCampaignStatus() {
		 return campaignStatus;
	 }

	 public WebElement getTargetSize() {
		 return targetSize;
	 }

	 public WebElement getExpectedClosedDate() {
		 return expectedClosedDate;
	 }

	 public WebElement getCreateCampaignBtn() {
		 return createCampaignBtn;
	 }
	 
	 
	 
}