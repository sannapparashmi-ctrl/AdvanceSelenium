package dataDrivenTesting;


import java.io.FileOutputStream;
import java.util.Properties;

public class WritePropertyFile {

	public static void main(String[] args) throws Throwable {
	Properties prop = new Properties();
	prop.setProperty("url", "https://www.fb.in");
	prop.setProperty("usn", "Admin@gmail.com");
	prop.setProperty("psw", "Admin@123");
	FileOutputStream fos = new FileOutputStream("./WritingConfig.properties");
	prop.store(fos, "Signin info");
	fos.close();
	}

}
