package org.ictkerala.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginpage {

	WebDriver driver;
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setUsername(String uname) {
		WebElement uname1=driver.findElement(By.id("user-name"));
		uname1.clear();
		uname1.sendKeys();
		
	}
	
	public void setPassword(String passw) {
		WebElement passw1=driver.findElement(By.id("password"));
		passw1.clear();
		passw1.sendKeys();
		
	}
		
	public void clickbtn() {
		WebElement bttn=driver.findElement(By.id("login-button"));
		bttn.click();
	}
	
	}


