package utility;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Locatorutility {
	Properties pro;
	
	public Locatorutility() throws IOException {
		FileReader fle=new FileReader("D:\\SDET\\Selenium\\Day06_mavenstart\\src\\test\\java\\utility\\Locatorutility.java");
		pro=new Properties();
		pro.load(fle);
	}

}
