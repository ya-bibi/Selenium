package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddItemToCart {

    public static void main(String[] args) {
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Scroll to bottom of page
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(2000);

            // Step 4: Verify 'RECOMMENDED ITEMS' are visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'recommended items')]")).isDisplayed()) {
                System.out.println("'RECOMMENDED ITEMS' section is visible.");
            }

            // Step 5: Click 'Add To Cart' on a recommended product
            driver.findElement(By.xpath("(//div[@id='recommended-item-carousel']//a[contains(text(),'Add to cart')])[1]")).click();
            Thread.sleep(2000);

            // Step 6: Click 'View Cart' button
            driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();
            Thread.sleep(2000);

            // Step 7: Verify product is displayed in cart page
            if (driver.findElement(By.xpath("//section[@id='cart_items']")).isDisplayed()) {
                System.out.println("Product from recommended items is successfully added to cart.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
