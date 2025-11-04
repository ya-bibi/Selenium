package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchProduct {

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

            // Step 6: Enter product name in search input and click search
            driver.findElement(By.id("search_product")).sendKeys("dress");
            driver.findElement(By.id("submit_search")).click();
            Thread.sleep(2000);

            // Step 7: Verify 'SEARCHED PRODUCTS' is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'Searched Products')]")).isDisplayed()) {
                System.out.println("'SEARCHED PRODUCTS' section is visible.");
            }

            // Step 8: Verify all related products are visible
            int productCount = driver.findElements(By.xpath("//div[@class='features_items']//div[@class='product-image-wrapper']")).size();
            if (productCount > 0) {
                System.out.println("Search results displayed: " + productCount + " products found.");
            } else {
                System.out.println("No products found for the search term.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
