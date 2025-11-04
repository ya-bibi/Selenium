package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterUser {

    public static void main(String[] args) {
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Verify home page is visible
            if (driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed()) {
                System.out.println("Home page is visible.");
            }

            // Step 4: Click on 'Signup / Login' button
            driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();

            // Step 5: Verify 'New User Signup!' is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'New User Signup!')]")).isDisplayed()) {
                System.out.println("'New User Signup!' is visible.");
            }

            // Step 6: Enter name and email address
            driver.findElement(By.name("name")).sendKeys("TestUser");
            String email = "testuser" + System.currentTimeMillis() + "@mail.com";
            driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(email);

            // Step 7: Click 'Signup' button
            driver.findElement(By.xpath("//button[contains(text(),'Signup')]")).click();

            // Step 8: Verify 'ENTER ACCOUNT INFORMATION' is visible
            if (driver.findElement(By.xpath("//b[contains(text(),'Enter Account Information')]")).isDisplayed()) {
                System.out.println("'ENTER ACCOUNT INFORMATION' is visible.");
            }

            // Step 9: Fill details
            driver.findElement(By.id("id_gender1")).click();
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("days")).sendKeys("1");
            driver.findElement(By.id("months")).sendKeys("January");
            driver.findElement(By.id("years")).sendKeys("2000");

            // Step 10 & 11: Select checkboxes
            driver.findElement(By.id("newsletter")).click();
            driver.findElement(By.id("optin")).click();

            // Step 12: Fill address details
            driver.findElement(By.id("first_name")).sendKeys("Test");
            driver.findElement(By.id("last_name")).sendKeys("User");
            driver.findElement(By.id("company")).sendKeys("TestCompany");
            driver.findElement(By.id("address1")).sendKeys("123 Test Street");
            driver.findElement(By.id("address2")).sendKeys("Suite 456");
            driver.findElement(By.id("country")).sendKeys("India");
            driver.findElement(By.id("state")).sendKeys("Karnataka");
            driver.findElement(By.id("city")).sendKeys("Bangalore");
            driver.findElement(By.id("zipcode")).sendKeys("560001");
            driver.findElement(By.id("mobile_number")).sendKeys("9876543210");

            // Step 13: Click 'Create Account' button
            driver.findElement(By.xpath("//button[contains(text(),'Create Account')]")).click();

            // Step 14: Verify 'ACCOUNT CREATED!' is visible
            if (driver.findElement(By.xpath("//b[contains(text(),'Account Created!')]")).isDisplayed()) {
                System.out.println("'ACCOUNT CREATED!' is visible.");
            }

            // Step 15: Click 'Continue' button
            driver.findElement(By.xpath("//a[contains(text(),'Continue')]")).click();
            Thread.sleep(2000);

            // Step 16: Verify 'Logged in as username' is visible
            if (driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed()) {
                System.out.println("User is logged in.");
            }

            // Step 17: Click 'Delete Account' button
            driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
            Thread.sleep(2000);

            // Step 18: Verify 'ACCOUNT DELETED!' is visible and click 'Continue'
            if (driver.findElement(By.xpath("//b[contains(text(),'Account Deleted!')]")).isDisplayed()) {
                System.out.println("'ACCOUNT DELETED!' is visible.");
            }
            driver.findElement(By.xpath("//a[contains(text(),'Continue')]")).click();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
