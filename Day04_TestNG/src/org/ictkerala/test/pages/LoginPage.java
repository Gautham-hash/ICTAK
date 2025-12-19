package org.ictkerala.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {


		protected WebDriver driver;
			
		
		public LoginPage(WebDriver driver) {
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
			
		public String text() {
		
		WebElement txt=driver.findElement(By.xpath("//h3[@data-test='error']"));
		String name=txt.getText();
		return name;
		}

		}


