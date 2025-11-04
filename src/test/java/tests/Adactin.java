package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Adactin {

    public static void main(String[] args) {
        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1 & 2: Launch browser and navigate to Adactin login page
            driver.get("https://adactin.com/HotelApp/");

            // Step 3: Enter invalid username and password
            driver.findElement(By.id("username")).sendKeys("wrongUser");
            driver.findElement(By.id("password")).sendKeys("wrongPass");

            // Step 4: Click Login button
            driver.findElement(By.id("login")).click();
            Thread.sleep(2000);

            // Step 5: Check for error message
            String errorMessage = driver.findElement(By.id("spanMessage")).getText();
            if (errorMessage.contains("Invalid Login details")) {
                System.out.println("Error message displayed: " + errorMessage);
            } else {
                System.out.println("Error message not displayed or text mismatch.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
