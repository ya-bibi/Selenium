package TestNGcases;

import org.testng.annotations.Test;

public class FirstCase {

	@Test(priority=1)
	void openApp() {
		
		System.out.println("opening application");
	}
	@Test(priority=2)
	void login() {
		
		System.out.println("login application");
	}
	@Test(priority=3)
	void logOut() {
		
		System.out.println("logout application");
	}
}
