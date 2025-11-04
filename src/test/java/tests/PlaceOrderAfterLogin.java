package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PlaceOrderAfterLogin {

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
            

            // Step 4: Click 'Signup / Login'
            driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();

            // Step 5: Fill signup details
            driver.findElement(By.name("name")).sendKeys("TestUser");
            String email = "testuser" + System.currentTimeMillis() + "@mail.com";
            driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(email);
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

            // Step 6: Verify 'ACCOUNT CREATED!' and click 'Continue'
            if (driver.findElement(By.xpath("//b[contains(text(),'Account Created!')]")).isDisplayed()) {
                System.out.println("Account created successfully.");
            }
            driver.findElement(By.xpath("//a[contains(text(),'Continue')]")).click();
            Thread.sleep(2000);

            // Step 7: Verify 'Logged in as username'
            if (driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed()) {
                System.out.println("User is logged in.");
            }

            
//=============================================>>>
//            // Step 4: Click 'Signup / Login'
//            driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
//
//            // Step 5: Fill email and password, then click 'Login'
//            driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("your_registered_email@mail.com");
//            driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("your_password");
//            driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
//
//            // Step 6: Verify 'Logged in as username'
//            if (driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed()) {
//                System.out.println("User is logged in.");
//            }

            // Step 7: Add product to cart
            driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();
            Thread.sleep(2000);

            // Step 8: Click 'Cart' button
            driver.findElement(By.xpath("//*[text()='View Cart']")).click();

            // Step 9: Verify cart page is displayed
            if (driver.findElement(By.xpath("//section[@id='cart_items']")).isDisplayed()) {
                System.out.println("Cart page is displayed.");
            }

            // Step 10: Click 'Proceed To Checkout'
            driver.findElement(By.xpath("//a[contains(text(),'Proceed To Checkout')]")).click();

            // Step 11: Verify Address Details and Review Your Order
            if (driver.findElement(By.xpath("//h2[contains(text(),'Address Details')]")).isDisplayed()) {
                System.out.println("Address details are visible.");
            }

            // Step 12: Enter description and click 'Place Order'
            driver.findElement(By.name("message")).sendKeys("Please deliver between 9 AM to 5 PM.");
            driver.findElement(By.xpath("//a[contains(text(),'Place Order')]")).click();

            // Step 13: Enter payment details
            driver.findElement(By.name("name_on_card")).sendKeys("Test User");
            driver.findElement(By.name("card_number")).sendKeys("4111111111111111");
            driver.findElement(By.name("cvc")).sendKeys("123");
            driver.findElement(By.name("expiry_month")).sendKeys("12");
            driver.findElement(By.name("expiry_year")).sendKeys("2026");

            // Step 14: Click 'Pay and Confirm Order'
            driver.findElement(By.id("submit")).click();

            // Step 15: Verify success message
            if (driver.findElement(By.xpath("//*[contains(text(),'Congratulations! Your order has been confirmed!')]")).isDisplayed()) {
                System.out.println("Order placed successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
