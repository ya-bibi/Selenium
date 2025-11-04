package day44;

import org.testng.annotations.Test;

public class SignUpTest {

	
	@Test(priority = 1,groups= {"regression"})
	void signUPByMail() {

		System.out.println("signup by email");
	}

	@Test(priority = 2,groups= {"regression"})
	void signUpByFacebook() {

		System.out.println("signup by facebook");
	}

	@Test(priority = 3,groups= {"regression"})
	void signUPByTwitter() {
		
		System.out.println("signup by Twitter");

	}
}

