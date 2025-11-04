package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AddProductToCart {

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

            // Step 4: Click 'Products' button
            driver.findElement(By.xpath("//a[@href='/products']")).click();
            Thread.sleep(2000);

            Actions actions = new Actions(driver);

            // Step 5: Hover over first product and click 'Add to cart'
            WebElement firstProduct = driver.findElement(By.xpath("(//div[@class='productinfo text-center'])[1]"));
            actions.moveToElement(firstProduct).perform();
            driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();
            Thread.sleep(2000);

            // Step 6: Click 'Continue Shopping'
            driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();
            Thread.sleep(1000);

            // Step 7: Hover over second product and click 'Add to cart'
            WebElement secondProduct = driver.findElement(By.xpath("(//div[@class='productinfo text-center'])[2]"));
            actions.moveToElement(secondProduct).perform();
            driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[3]")).click(); // Adjust index if needed
            Thread.sleep(2000);

            // Step 8: Click 'View Cart'
            driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();
            Thread.sleep(2000);

            // Step 9: Verify both products are added to Cart
            boolean firstProductInCart = driver.findElements(By.xpath("//tr[contains(@id,'product-')][1]")).size() > 0;
            boolean secondProductInCart = driver.findElements(By.xpath("//tr[contains(@id,'product-')][2]")).size() > 0;

            if (firstProductInCart && secondProductInCart) {
                System.out.println("Both products are added to the cart.");
            } else {
                System.out.println("One or both products are missing in the cart.");
            }

            // Step 10: Verify prices, quantity, and total
            for (int i = 1; i <= 2; i++) {
                String price = driver.findElement(By.xpath("(//td[@class='cart_price'])[" + i + "]")).getText();
                String quantity = driver.findElement(By.xpath("(//button[@class='disabled'])[" + i + "]")).getText();
                String total = driver.findElement(By.xpath("(//td[@class='cart_total'])[" + i + "]")).getText();

                System.out.println("Product " + i + " - Price: " + price + ", Quantity: " + quantity + ", Total: " + total);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
