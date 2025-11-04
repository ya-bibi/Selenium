package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyFacebookLogo {

    public static void main(String[] args) {
      
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to Facebook
            driver.get("https://www.facebook.com");

            // Step 3: Check if Facebook logo is displayed
            boolean isLogoVisible = driver.findElement(By.xpath("//img[contains(@alt, 'Facebook')]")).isDisplayed();

            if (isLogoVisible) {
                System.out.println("Facebook logo is visible.");
            } else {
                System.out.println("Facebook logo is NOT visible.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
