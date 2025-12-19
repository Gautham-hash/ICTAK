package testcases;

import java.io.IOException;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.Test;

import base.Testbase;
import pages.LoginPage;

public class LoginTest extends Testbase{
	
	LoginPage obj;
	@BeforeClass
	public void LoginPage() throws IOException {
		obj= new LoginPage(driver);
	}
	@Test
	public void tc001() {
		obj.setUsername("error_user");
		obj.setPassword("secret_sauce");
		obj.clkbtn();
	}
		
	

}
