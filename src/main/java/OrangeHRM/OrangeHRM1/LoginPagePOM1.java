package OrangeHRM.OrangeHRM1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPagePOM1 {
   WebDriver driver;
   
   //constructor
   public LoginPagePOM1(WebDriver driver)
   {	
	   this.driver=driver;
	   PageFactory.initElements(driver, this);
   }
   
   //locators
   
	 @FindBy (xpath ="//input[@name='username']") WebElement userName;
	 @FindBy (xpath = "//input[@name='password']")WebElement passWord;
	 @FindBy (xpath= "//button[@type='submit']") WebElement button;
	 @FindBy (xpath="//span[text()='Required']") WebElement requiredErroruser;
	 @FindBy (xpath="//span[text()='Required']") WebElement requiredErrorpwd;
	
	
	//Action methods
	public void setUsername(String name)
	{
		 userName.clear();
		userName.sendKeys(name);
	}
	 public void clearUsername()
	 {
	        userName.clear();
	    }
	public void setPassword(String pwd)
	{
		passWord.clear();
		passWord.sendKeys(pwd);
	}
	public void clickButton()
	{
		button.click();
	}
	//user name missing
	 public boolean isRequiredErrorDisplayed()
	 {
	        return requiredErroruser.isDisplayed();
	 }
	 public String getRequiredErrorText()
	 {
	        return requiredErroruser.getText();
	 }
	 //password missing
	 
	 public boolean isRequiredErrorDisplayedpwd()
	 {
	        return requiredErrorpwd.isDisplayed();
	 }
	 public String getRequiredErrorTextpwd()
	 {
	        return requiredErrorpwd.getText();
	 }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
