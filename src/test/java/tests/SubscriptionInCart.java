package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SubscriptionInCart {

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

            // Step 4: Click 'Cart' button and scroll to footer
            driver.findElement(By.xpath("//a[@href='/view_cart']")).click();
            Thread.sleep(2000);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(2000);

            // Step 5: Verify 'SUBSCRIPTION' text is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'Subscription')]")).isDisplayed()) {
                System.out.println("'SUBSCRIPTION' section is visible.");
            }

            // Step 6: Enter email and click arrow button
            driver.findElement(By.id("susbscribe_email")).sendKeys("testuser@mail.com");
            driver.findElement(By.id("subscribe")).click();
            Thread.sleep(2000);

            // Step 7: Verify success message
            if (driver.findElement(By.xpath("//*[contains(text(),'You have been successfully subscribed!')]")).isDisplayed()) {
                System.out.println("Subscription success message is visible.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
