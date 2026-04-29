package dataDrivenTesting;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadPropertyFile {

	public static void main(String[] args) throws Throwable {
	FileInputStream fis = new FileInputStream("./config.properties");
	Properties prop = new Properties();
	prop.load(fis);
	String url = prop.getProperty("TestUrl");
	System.out.println(url);
	String usn = prop.getProperty("TestUsn");
	System.out.println(usn);
	String psw = prop.getProperty("TestPsw");
	System.out.println(psw);
	fis.close();
	

	}

}
