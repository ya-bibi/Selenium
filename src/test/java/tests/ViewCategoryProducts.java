package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ViewCategoryProducts {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to URL
            driver.get("http://automationexercise.com");

            // Step 3: Verify categories are visible on left sidebar
            if (driver.findElement(By.xpath("//div[@class='left-sidebar']")).isDisplayed()) {
                System.out.println("Categories are visible on the sidebar.");
            }

            // Step 4: Click on 'Women' category
            driver.findElement(By.xpath("//a[contains(@href,'Women')]")).click();
            Thread.sleep(1000);

            // Step 5: Click on 'Dress' under 'Women' category
            driver.findElement(By.xpath("//div[@id='Women']//a[contains(text(),'Dress')]")).click();
            Thread.sleep(2000);

            // Step 6: Verify category page and confirm text
            if (driver.findElement(By.xpath("//h2[contains(text(),'Women - Dress Products')]")).isDisplayed()) {
                System.out.println("Category page for 'WOMEN - DRESS PRODUCTS' is displayed.");
            }

            // Step 7: Click on a sub-category under 'Men' (e.g., T-Shirts)
            driver.findElement(By.xpath("//a[contains(@href,'Men')]")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//div[@id='Men']//a[contains(text(),'Tshirts')]")).click();
            Thread.sleep(2000);

            // Step 8: Verify user is navigated to that category page
            if (driver.findElement(By.xpath("//h2[contains(text(),'Men - Tshirts Products')]")).isDisplayed()) {
                System.out.println("Navigated to 'MEN - TSHIRTS PRODUCTS' category page.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
