package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PlaceOrderWithRegistration {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Verify home page is visible
            if (driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed()) {
                System.out.println("Home page is visible.");
            }

            // Step 4: Add product to cart
            driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();
            Thread.sleep(2000);

            // Step 5: Click 'Cart' button
            driver.findElement(By.xpath("//*[text()='View Cart']")).click();

            // Step 6: Verify cart page is displayed
            if (driver.findElement(By.xpath("//section[@id='cart_items']")).isDisplayed()) {
                System.out.println("Cart page is displayed.");
            }

            // Step 7: Click 'Proceed To Checkout'
            driver.findElement(By.xpath("//a[contains(text(),'Proceed To Checkout')]")).click();

            // Step 8: Click 'Register / Login' button
            driver.findElement(By.xpath("//u[contains(text(),'Register / Login')]")).click();

            // Step 9: Fill all details in Signup and create account
            driver.findElement(By.name("name")).sendKeys("TestUser");
            driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("testuser" + System.currentTimeMillis() + "@mail.com");
            driver.findElement(By.xpath("//button[contains(text(),'Signup')]")).click();

            // Fill account details
            driver.findElement(By.id("id_gender1")).click();
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("days")).sendKeys("1");
            driver.findElement(By.id("months")).sendKeys("January");
            driver.findElement(By.id("years")).sendKeys("2000");
            driver.findElement(By.id("first_name")).sendKeys("Test");
            driver.findElement(By.id("last_name")).sendKeys("User");
            driver.findElement(By.id("address1")).sendKeys("123 Test Street");
            driver.findElement(By.id("state")).sendKeys("TestState");
            driver.findElement(By.id("city")).sendKeys("TestCity");
            driver.findElement(By.id("zipcode")).sendKeys("12345");
            driver.findElement(By.id("mobile_number")).sendKeys("1234567890");
            driver.findElement(By.xpath("//button[contains(text(),'Create Account')]")).click();

            // Step 10: Verify 'ACCOUNT CREATED!' and click 'Continue'
            if (driver.findElement(By.xpath("//b[contains(text(),'Account Created!')]")).isDisplayed()) {
                System.out.println("Account created successfully.");
            }
            driver.findElement(By.xpath("//a[contains(text(),'Continue')]")).click();
            Thread.sleep(2000);

            // Step 11: Verify 'Logged in as username'
            if (driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed()) {
                System.out.println("User is logged in.");
            }

            // Step 12: Click 'Cart' button
            driver.findElement(By.xpath("//a[@href='/view_cart']")).click();

            // Step 13: Click 'Proceed To Checkout'
            driver.findElement(By.xpath("//a[contains(text(),'Proceed To Checkout')]")).click();

            // Step 14: Verify Address Details and Review Your Order
            if (driver.findElement(By.xpath("//h2[contains(text(),'Address Details')]")).isDisplayed()) {
                System.out.println("Address details are visible.");
            }

            // Step 15: Enter description and click 'Place Order'
            driver.findElement(By.name("message")).sendKeys("Please deliver between 9 AM to 5 PM.");
            driver.findElement(By.xpath("//a[contains(text(),'Place Order')]")).click();

            // Step 16: Enter payment details
            driver.findElement(By.name("name_on_card")).sendKeys("Test User");
            driver.findElement(By.name("card_number")).sendKeys("4111111111111111");
            driver.findElement(By.name("cvc")).sendKeys("123");
            driver.findElement(By.name("expiry_month")).sendKeys("12");
            driver.findElement(By.name("expiry_year")).sendKeys("2026");

            // Step 17: Click 'Pay and Confirm Order'
            driver.findElement(By.id("submit")).click();

            // Step 18: Verify success message
            if (driver.findElement(By.xpath("//*[contains(text(),'Congratulations! Your order has been confirmed!')]")).isDisplayed()) {
                System.out.println("Order placed successfully.");
            }

            // Step 19: Click 'Delete Account'
            driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
            
            //Step 20: Verify account deleted message
            if (driver.findElement(By.xpath("//*[contains(text(),'Account Deleted!')]")).isDisplayed()) {
                System.out.println("Account deleted successfully.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

