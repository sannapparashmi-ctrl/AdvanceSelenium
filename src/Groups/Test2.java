package Groups;

import org.testng.annotations.Test;

public class Test2 {
	@Test(groups = "smokeTc")
	public void m1() {
		System.out.println("This is Test2 class and m1");
	}
	@Test(groups = "functionalTc")
	public void m2() {
		System.out.println("This is Test2 class and m2");
	}
	@Test(groups = {"smokeTc","functionalTc"})
	public void m3() {
		System.out.println("This is Test1 class and m3");
	}
	@Test(dataProvider = "loginCred",dataProviderClass = Test3.class)
	public void testcase(String usn, String psw) {
		System.out.println(usn+"\t"+psw);
	}
}
