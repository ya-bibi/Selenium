package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class Login2Steps {
	WebDriver driver=null;
	LoginPage login;
	
	@After
	public void teardown() {
		driver.quit();
	}
	@Given("browser is open")
	public void is_open()
	{
		System.out.println("Inside Step- browser is open");
		// System.setProperty("webdriver.chrome.driver","C:/Users/sekumarp/CucumberJava/src/test/resources/drivers/chromedriver.exe");
		
		driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		
		driver.manage().window().maximize();

	}

	@And("user is on login page")
	public void userisonloginpage()
	{
		
		
		driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
		
		
	}

	@When("^user enters (.*) and (.*)$")
	public void user_enters_username_and_password(String username,String password)
	{
		login=new LoginPage(driver);
		
		login.enterUsername(username);
		login.enterPassword(password);
		
		//driver.findElement(By.id("username")).sendKeys(username);
		//driver.findElement(By.id("password")).sendKeys(password);
	}
	
	@And("user clicks on login")
	public void user_clicks_on_login()
	{
		login.clickSubmit();
//		//driver.findElement(By.id("submit")).click();
//		
	}

	
	@Then("user is navigated to the home page")
	public void user_is_navigated_to_the_home_page()
	{
		login.checkLogOutIsDisplayed();
	}
 
	@Then("user verify url is having text {string}")
	public void user_verify_url_is_having_text(String input) {
		driver.getCurrentUrl().contains(input);
	}
 
	@Then("user verify message is having text {string}")
	public void verifyText(String message) {
		login.verifyText(message);
	}
}
