package kplogin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Kploginclass 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"ulogin\"]") WebElement user;
	@FindBy(xpath="//*[@id=\"upass\"]") WebElement passwrd;
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]") WebElement loginbtn;
	
	public Kploginclass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	
	public void login(String username,String pass)
	{
		user.sendKeys(username);
		passwrd.sendKeys(pass);
		loginbtn.click();
	}

}
