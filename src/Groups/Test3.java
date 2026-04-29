package Groups;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test3 {
@DataProvider(name="loginCred")
public String[][] dataSupplier(){
	String [][] data = {{"Admin","Admin123"},{"User","User123"},{"Xyz","Xyz123"}};
//	String [][] data = new String[3][2];
//	data[0][0]="Admin";
//	data[0][1]="Admin123";
//	data[1][0]="User";
//	data[1][1]="User123";
//	data[2][0]="Xyz";
//	data[2][1]="Xyz123";
	return data;
}
@Test(dataProvider = "loginCred")
public void testcase(String usn, String psw) {
	System.out.println(usn+"\t"+psw);
}


}



