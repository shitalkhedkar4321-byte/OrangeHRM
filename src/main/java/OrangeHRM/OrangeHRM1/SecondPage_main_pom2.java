package OrangeHRM.OrangeHRM1;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SecondPage_main_pom2
{
	WebDriver driver;
	SecondPage_main_pom2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//locators
	@FindBy (xpath= "//span[@class='oxd-userdropdown-tab']") WebElement dropdownButton;
	@FindBy (xpath= "//a[text()='Logout']") WebElement logOut;
	@FindBy(xpath="//span[text()='PIM']") WebElement element_PIM;
	

	
	//Actions Method
	public void clickOnDropdownButton()
	{
		dropdownButton.click();
	}
	public void clickLogoutButton()
	{
		logOut.click();
	}
	public void clickPIM()
	{
		Actions act=new Actions(driver);
		act.keyDown(Keys.CONTROL).click(element_PIM).keyUp(Keys.CONTROL).perform();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
