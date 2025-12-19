package org.ictkerala.test.testcases;




import org.ictkerala.test.Loginpage;



public class LoginTest extends Configuration {
	Loginpage obj;
	
	public LoginTest() {
		setUp();
		obj = new Loginpage(driver);
	}
	
		
		
		public void tc001() {
			
		obj.setUsername("test");
		obj.setPassword("test");
		obj.clickbtn();
		}
		
		
//		public void tc002() {
//			obj.setUsername("standard_user");
//			obj.setPassword("");
//			obj.clickbtn();
//		}
		



	}


