package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyAllProduct {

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

            // Step 4: Click on 'Products' button
            driver.findElement(By.xpath("//a[@href='/products']")).click();
            Thread.sleep(2000);

            // Step 5: Verify ALL PRODUCTS page is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'All Products')]")).isDisplayed()) {
                System.out.println("Navigated to ALL PRODUCTS page.");
            }

            // Step 6: Verify products list is visible
            if (driver.findElement(By.xpath("//div[@class='features_items']")).isDisplayed()) {
                System.out.println("Product list is visible.");
            }

            // Step 7: Click on 'View Product' of first product
            driver.findElement(By.xpath("(//a[contains(text(),'View Product')])[1]")).click();
            Thread.sleep(2000);

            // Step 8: Verify user is on product detail page
            if (driver.findElement(By.xpath("//div[@class='product-information']")).isDisplayed()) {
                System.out.println("Product detail page is displayed.");
            }

            // Step 9: Verify product details
            String name = driver.findElement(By.xpath("//div[@class='product-information']//h2")).getText();
            String category = driver.findElement(By.xpath("//p[contains(text(),'Category')]")).getText();
            String price = driver.findElement(By.xpath("//span/span")).getText();
            String availability = driver.findElement(By.xpath("//b[contains(text(),'Availability')]/following-sibling::text()[1]")).getText().trim();
            String condition = driver.findElement(By.xpath("//b[contains(text(),'Condition')]/following-sibling::text()[1]")).getText().trim();
            String brand = driver.findElement(By.xpath("//b[contains(text(),'Brand')]/following-sibling::text()[1]")).getText().trim();

            System.out.println("Product Name: " + name);
            System.out.println("Category: " + category);
            System.out.println("Price: " + price);
            System.out.println("Availability: " + availability);
            System.out.println("Condition: " + condition);
            System.out.println("Brand: " + brand);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
