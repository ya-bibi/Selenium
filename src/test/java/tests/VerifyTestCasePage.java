package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTestCasePage {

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

            // Step 4: Click on 'Test Cases' button
            driver.findElement(By.xpath("//a[contains(text(),'Test Cases')]")).click();
            Thread.sleep(2000);

            // Step 5: Verify user is navigated to test cases page
            if (driver.findElement(By.xpath("//h2[contains(text(),'Test Cases')]")).isDisplayed()) {
                System.out.println("Test Cases page is displayed successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
