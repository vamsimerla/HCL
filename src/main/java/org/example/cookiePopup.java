import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class cookiePopup {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open cookie consent demo website
            driver.get("https://www.cookie.eu/sample-cookie-prompt");

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(15));

            System.out.println("Website opened successfully!");

            // Wait for Accept All Cookies button
            WebElement acceptButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept all cookies')]")
                    )
            );

            // Click Accept Cookies
            acceptButton.click();

            System.out.println("Cookies accepted successfully!");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            // Close browser
            driver.quit();
        }
    }
}