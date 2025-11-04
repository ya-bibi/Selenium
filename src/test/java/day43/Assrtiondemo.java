package day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assrtiondemo {
	
	@Test
	void testTitle() {
	
	String exp_title="opencart";
	String act_title="opencart";
	
	Assert.assertEquals(exp_title, act_title);

}
}
