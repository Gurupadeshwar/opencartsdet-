package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//h2[normalize-space()='My Account']") // MyAccount Page heading
	WebElement msgHeading;
	
	@FindBy(css ="aside[id='column-right'] a:nth-child(1)" )
	WebElement lnkLogOut;
	
	
	public boolean isMyAccountPageExists() {
		try
		{
				return (msgHeading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
		public void clickLogout() {
			lnkLogOut.click();		
			}
}
