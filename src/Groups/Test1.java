package Groups;

import org.testng.annotations.Test;
@Test(groups ="Test1")
public class Test1 {
	@Test(groups = "smokeTc")
	public void m1() {
		System.out.println("This is Test1 class and m1");
	}
	@Test(groups = "functionalTc")
	public void m2() {
		System.out.println("This is Test1 class and m2");
	}
	@Test(groups = {"smokeTc","functionalTc"})
	public void m3() {
		System.out.println("This is Test1 class and m3");
	}
}
