package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLogo {

    public static void main(String[] args) {
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to Google
            driver.get("https://www.google.com");

            // Accept cookies if prompted (optional, depending on region)
            try {
                driver.findElement(By.xpath("//div[contains(text(),'I agree') or contains(text(),'Accept all')]")).click();
            } catch (Exception ignored) {}

            // Step 3: Check if Google logo is displayed
            boolean isLogoVisible = driver.findElement(By.xpath("//img[@alt='Google']")).isDisplayed();

            if (isLogoVisible) {
                System.out.println("Google logo is visible.");
            } else {
                System.out.println("Google logo is NOT visible.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
