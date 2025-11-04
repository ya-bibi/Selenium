package StepsforHooks;
 
import java.time.Duration;
import java.util.concurrent.TimeUnit;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.*;
 
public class HooksSteps
{
	WebDriver driver=null;
	
	@Before(order=1)
	public void browserSetup()
	{
		
		System.out.println("I am inside browser setup");
//		System.setProperty("webdriver.chrome.driver","src/test/resources/drivers/chromedriver.exe");
		driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
 
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		
		driver.manage().window().maximize();
 
	}
	@Before(order=0)
	public void setup2()
	{
		System.out.println("I am inside setup2");
	}
	
	@After
	public void tearDown()
	{
		System.out.println("I am inside teardown");
		driver.close();
		driver.quit();
	}
	
	@After(order=1)
	public void tearDown2()
	{
		System.out.println("I am inside teardown2");
	}
	@BeforeStep
	public void beforeSteps()
	{
		System.out.println("I am inside before steps");
	}
	@AfterStep
	public void afterSteps()
	{
		System.out.println("I am inside after steps");
	}
	
	@Given("user is on login page")
	public void user_is_on_login_page()
	{
	}
 
	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password()
	{
	}
 
	@And("clicks on login button")
	public void clicks_on_login_button()
	{
	}
 
	@Then("user is navigated to the home page")
	public void user_is_navigated_to_the_home_page()
	{
	}
// 
// 
 
}
 
 