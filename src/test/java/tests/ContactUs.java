package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import java.io.File;

public class ContactUs {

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

            // Step 4: Click on 'Contact Us' button
            driver.findElement(By.xpath("//a[contains(text(),'Contact us')]")).click();
            Thread.sleep(2000);

            // Step 5: Verify 'GET IN TOUCH' is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'Get In Touch')]")).isDisplayed()) {
                System.out.println("'GET IN TOUCH' section is visible.");
            }

            // Step 6: Enter name, email, subject, and message
            driver.findElement(By.name("name")).sendKeys("Test User");
            driver.findElement(By.name("email")).sendKeys("testuser@mail.com");
            driver.findElement(By.name("subject")).sendKeys("Test Subject");
            driver.findElement(By.name("message")).sendKeys("This is a test message for contact form.");

            // Step 7: Upload file
            File file = new File("path/to/samplefile.txt"); // Replace with actual file path
            driver.findElement(By.name("upload_file")).sendKeys(file.getAbsolutePath());

            // Step 8: Click 'Submit' button
            driver.findElement(By.name("submit")).click();
            Thread.sleep(1000);

            // Step 9: Click OK on alert
            Alert alert = driver.switchTo().alert();
            alert.accept();
            Thread.sleep(2000);

            // Step 10: Verify success message
            if (driver.findElement(By.xpath("//*[contains(text(),'Success! Your details have been submitted successfully.')]")).isDisplayed()) {
                System.out.println("Success message is visible.");
            }

            // Step 11: Click 'Home' button and verify home page
            driver.findElement(By.xpath("//a[contains(text(),'Home')]")).click();
            Thread.sleep(2000);
            if (driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed()) {
                System.out.println("Returned to home page successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
