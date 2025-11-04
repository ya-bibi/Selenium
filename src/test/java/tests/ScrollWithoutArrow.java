package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollWithoutArrow {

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

            // Step 4: Scroll down to bottom of the page
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(2000);

            // Step 5: Verify 'SUBSCRIPTION' is visible
            if (driver.findElement(By.xpath("//h2[contains(text(),'Subscription')]")).isDisplayed()) {
                System.out.println("'SUBSCRIPTION' section is visible.");
            }

            // Step 6: Scroll up to top of the page
            js.executeScript("window.scrollTo(0, 0);");
            Thread.sleep(2000);

            // Step 7: Verify top text is visible
            if (driver.findElement(By.xpath("//*[contains(text(),'Full-Fledged practice website for Automation Engineers')]")).isDisplayed()) {
                System.out.println("Page scrolled up successfully and top text is visible.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
