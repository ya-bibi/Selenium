package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyCartQuantity {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Verify home page is visible
            WebElement logo = driver.findElement(By.xpath("//*[@alt='Website for automation practice']"));
            if (logo.isDisplayed()) {
                System.out.println("Home page is visible.");
            }

            // Step 4: Click 'View Product' for any product
            driver.findElement(By.xpath("(//*[text()='View Product'])[1]")).click();

            // Step 5: Verify product detail is opened
            WebElement productInfo = driver.findElement(By.xpath("//*[@class='product-information']"));
            if (productInfo.isDisplayed()) {
                System.out.println("Product detail page is opened.");
            }

            // Step 6: Increase quantity to 4
            WebElement quantityInput = driver.findElement(By.id("quantity"));
            quantityInput.clear();
            quantityInput.sendKeys("4");

            // Step 7: Click 'Add to cart'
            driver.findElement(By.xpath("//*[@class='btn btn-default cart']")).click();

            // Step 8: Click 'View Cart'
            Thread.sleep(2000); // Wait for modal to appear
            driver.findElement(By.xpath("//*[text()='View Cart']")).click();

            // Step 9: Verify product is displayed with quantity 4
            WebElement quantityElement = driver.findElement(By.xpath("//button[@class='disabled']"));
            String quantity = quantityElement.getText();
            if (quantity.equals("4")) {
                System.out.println("Test Passed: Quantity in cart is 4.");
            } else {
                System.out.println("Test Failed: Expected quantity 4 but found " + quantity);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}

