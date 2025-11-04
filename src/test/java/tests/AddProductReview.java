package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddProductReview {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Click on 'Products' button
            driver.findElement(By.xpath("//a[@href='/products']")).click();
            Thread.sleep(2000);

            // Step 4: Verify user is on ALL PRODUCTS page
            if (driver.findElement(By.xpath("//h2[contains(text(),'All Products')]")).isDisplayed()) {
                System.out.println("Navigated to ALL PRODUCTS page.");
            }

            // Step 5: Click on 'View Product' button
            driver.findElement(By.xpath("(//a[contains(text(),'View Product')])[1]")).click();
            Thread.sleep(2000);

            // Step 6: Verify 'Write Your Review' is visible
            if (driver.findElement(By.xpath("//*[contains(text(),'Write Your Review')]")).isDisplayed()) {
                System.out.println("Write Your Review' section is visible.");
            }

            // Step 7: Enter name, email, and review
            driver.findElement(By.id("name")).sendKeys("Test User");
            driver.findElement(By.id("email")).sendKeys("testuser@mail.com");
            driver.findElement(By.id("review")).sendKeys("This is a great product. Highly recommended!");

            // Step 8: Click 'Submit' button
            driver.findElement(By.id("button-review")).click();
            Thread.sleep(2000);

            // Step 9: Verify success message
            if (driver.findElement(By.xpath("//*[contains(text(),'Thank you for your review.')]")).isDisplayed()) {
                System.out.println("Review submitted successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
