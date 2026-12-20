
package selenium_demo.selenium_demo;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

public class IonCudose {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://vvce.ion-education.in/login");

            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
            );

            // Enter username
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("username")
            )).sendKeys("manjunathmadhu290@gmail.com");

            // Enter password
            driver.findElement(By.id("password"))
                  .sendKeys("Madhu1234@ckm");

            // Click login button
            driver.findElement(
                By.xpath("//button[@type='submit']")
            ).click();

        
            wait.until(ExpectedConditions.not(
                ExpectedConditions.urlContains("/login")
            ));

          
            if (!driver.getCurrentUrl().contains("/login")) {
                System.out.println("LOGIN PASS");
            } else {
                System.out.println("LOGIN FAIL");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            driver.quit();
        }
    }
}
