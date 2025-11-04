package day43;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {
	
	@Test
	void xyz() {
		
		System.out.println("xyz from c2");
	}
	
	@AfterTest
	
	void at() {
		System.out.println("after test method");
	}

}



