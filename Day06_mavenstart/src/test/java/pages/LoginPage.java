package pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.Locatorutility;

public class LoginPage extends Locatorutility{
	WebDriver driver;
	
//	@FindBy(id="user-name")
//	WebElement uname1;
	
	
	@FindBy(id="password")
	WebElement passw1;
	
	@FindBy(id="login-button")
	WebElement bttn;
	
	public LoginPage(WebDriver driver) throws IOException {
		super();
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
		
	public void setUsername(String uname) {
		WebElement uname1=driver.findElement(By.id(pro.)));
		uname1.sendKeys(uname);
	}
	
	public void setPassword(String passw) {
		
		passw1.sendKeys(passw);
	}
	
	public void clkbtn() {
		
		bttn.click();
	}
}
