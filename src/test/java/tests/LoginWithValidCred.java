package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginWithValidCred {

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
            Thread.sleep(2000);

            // Step 5: Verify 'Login to your account' is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]")).isDisplayed()) {
                System.out.println("'Login to your account' is visible.");
            }

            // Step 6: Enter correct email and password
            driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("your_email@example.com");
            driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("your_password");

            // Step 7: Click 'login' button
            driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
            Thread.sleep(2000);

            // Step 8: Verify 'Logged in as username' is visible
            if (driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed()) {
                System.out.println("Login successful. 'Logged in as username' is visible.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
