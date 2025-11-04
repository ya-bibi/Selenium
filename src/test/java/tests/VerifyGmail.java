package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyGmail {

    public static void main(String[] args) {
      
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to Google
            driver.get("https://www.google.com");

           
            try {
                driver.findElement(By.xpath("//div[contains(text(),'Accept all') or contains(text(),'I agree')]")).click();
            } catch (Exception ignored) {}

            // Step 3: Click on 'Gmail' link
            driver.findElement(By.linkText("Gmail")).click();
            Thread.sleep(2000); // Wait for page to load

            // Step 4: Verify the title contains "Gmail"
            String title = driver.getTitle();
            if (title.contains("Gmail")) {
                System.out.println("Test Passed: Title is '" + title + "'");
            } else {
                System.out.println("Test Failed: Unexpected title - '" + title + "'");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
