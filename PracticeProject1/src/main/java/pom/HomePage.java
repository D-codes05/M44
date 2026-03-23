package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
    public HomePage(WebDriver driver) {
    	this.driver = driver;
    	PageFactory.initElements(driver,this);
    }
    
    @FindBy(linkText="Campaigns")
    private WebElement campaigns;
    
    @FindBy(linkText ="Products")
    private WebElement products;
    
    @FindBy(xpath = "//span[text()='Create Campaign']")
    private WebElement createCampaign;
    
    @FindBy(xpath = "//div[@class='user-icon']")
    private WebElement userIcon;
    
    @FindBy(xpath = "//div[@role='alert']")
    private WebElement toastMsg;
    
    @FindBy(xpath="//div[@class='dropdown-item logout']")
	private WebElement LOGOUT;
    
    public WebElement getCampaigns() {
		return campaigns;
	}

	public WebElement getProducts() {
		return products;
	}

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	public WebElement getUserIcon() {
		return userIcon;
	}

	public WebElement getToastMsg() {
		return toastMsg;
	}

	public WebElement getLOGOUT() {
		return LOGOUT;
	}

	
}
