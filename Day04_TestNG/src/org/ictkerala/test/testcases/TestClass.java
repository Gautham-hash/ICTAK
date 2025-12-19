package org.ictkerala.test.testcases;

import org.ictkerala.test.base.TestBase;
import org.ictkerala.test.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestClass extends TestBase{


		LoginPage obj;
		@BeforeClass
		public void LoginPage() {
			obj=new LoginPage(driver);
		}
		
	
	@Test
	public void tc001() {
			
			obj.setUsername("test");
			obj.setPassword("test");
			obj.clickbtn();
			String name=obj.text();
			Assert.assertEquals(true, false);
	
			}
	}
