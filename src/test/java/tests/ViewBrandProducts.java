package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ViewBrandProducts {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Click on 'Products' button
            driver.findElement(By.xpath("//*[@href='/products']")).click();
            Thread.sleep(2000);

            // Step 4: Verify that Brands are visible on left sidebar
            if (driver.findElement(By.xpath("//div[@class='brands_products']")).isDisplayed()) {
                System.out.println("Brands are visible on the sidebar.");
            }

            // Step 5: Click on any brand name (e.g., Polo)
            driver.findElement(By.xpath("//a[@href='/brand_products/Polo']")).click();
            Thread.sleep(2000);

            // Step 6: Verify brand page and products
            if (driver.findElement(By.xpath("//h2[contains(text(),'Brand - Polo Products')]")).isDisplayed()) {
                System.out.println("Navigated to Polo brand page and products are displayed.");
            }

            // Step 7: Click on another brand (e.g., H&M)
            driver.findElement(By.xpath("//a[@href='/brand_products/H&M']")).click();
            Thread.sleep(2000);

            // Step 8: Verify new brand page and products
            if (driver.findElement(By.xpath("//h2[contains(text(),'Brand - H&M Products')]")).isDisplayed()) {
                System.out.println("Navigated to H&M brand page and products are displayed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
