package OrangeHRM.OrangeHRM1;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;



public class AppTest {
	WebDriver driver;
	LoginPagePOM1 login;
	SecondPage_main_pom2 ob2;
	SoftAssert soft = new SoftAssert();
	
	@BeforeClass
    public void setup()
    {
    	driver=new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	driver.manage().window().maximize();
    	//POM initialization 
    	login=new LoginPagePOM1(driver);
    	 ob2=new SecondPage_main_pom2(driver);
    }
    
    @Test(priority = 1)
    public void loginPage() 
    {
        login.setUsername("Admin");
        login.setPassword("admin123");
        login.clickButton();
    }
    @Test(priority = 2)
    public void validation() throws InterruptedException
    {
    	ob2.clickOnDropdownButton();
    	Thread.sleep(1000);
    	ob2.clickLogoutButton();
    }
   
    @Test(priority = 3, dependsOnMethods = "validation")
    public void login_with_Missing_Username() {

        login.clearUsername();      // IMPORTANT
        login.setPassword("Admin");
        login.clickButton();

        soft.assertTrue(login.isRequiredErrorDisplayed(), "Required error message not displayed");

        soft.assertEquals(login.getRequiredErrorText(), "Required", "Validation message mismatch");

        soft.assertAll();
    }
    
    @AfterMethod
    public void refreshPage()
    {
    	driver.navigate().refresh();
    	WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
    	mywait.until(ExpectedConditions.titleContains("OrangeHRM"));
    }
    	
   @Test(priority = 4 )
	public void registration_with_Missing_password()
	{
    	login.setUsername("Admin");
    	login.clickButton();
    	 soft.assertTrue(login.isRequiredErrorDisplayedpwd(), "Required error message not displayed");

         soft.assertEquals(login.getRequiredErrorTextpwd(), "Required", "Validation message mismatch");

         soft.assertAll();
    	
	}
   @AfterMethod
   public void refreshPageagain()
   {
   	driver.navigate().refresh();
   	WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
   	mywait.until(ExpectedConditions.titleContains("OrangeHRM"));
   }
   @Test(priority = 5)
   public void loginPage2() 
   {
       login.setUsername("Admin");
       login.setPassword("admin123");
       login.clickButton();
   }
   @Test(priority = 6)
   public void openPIMPage() {
	   ob2.clickPIM();
	   
	   Set<String> allWindows = driver.getWindowHandles();
	   List<String> allWindowsList=new ArrayList<String>(allWindows);
	   driver.switchTo().window(allWindowsList.get(1));
	   System.out.println("Get cuurent URL...................... "+driver.getCurrentUrl());
   }
   
   
   
   
} 	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
	
    

