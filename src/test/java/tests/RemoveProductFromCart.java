package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RemoveProductFromCart {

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

            // Step 4: Add product to cart
            driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();
            Thread.sleep(2000);

            // Step 5: Click 'Cart' button
            driver.findElement(By.xpath("//*[text()='View Cart']")).click();

            // Step 6: Verify cart page is displayed
            if (driver.findElement(By.xpath("//section[@id='cart_items']")).isDisplayed()) {
                System.out.println("Cart page is displayed.");
            }

            // Step 7: Click 'X' button to remove product
            driver.findElement(By.xpath("//a[@class='cart_quantity_delete']")).click();
            Thread.sleep(2000); // Wait for cart to update

            // Step 8: Verify product is removed
            boolean isCartEmpty = driver.findElements(By.xpath("//tr[@id='product-1']")).isEmpty();
            if (isCartEmpty) {
                System.out.println("Product successfully removed from cart.");
            } else {
                System.out.println("Product was not removed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
