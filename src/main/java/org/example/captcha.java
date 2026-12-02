import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class captcha {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open your authorized test website
            driver.get("https://www.google.com/recaptcha/api2/demo");

            System.out.println("Website opened successfully");

            // Wait for CAPTCHA to appear
            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(30));

            WebElement captcha = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("iframe[src*='recaptcha']")
                    )
            );

            System.out.println("CAPTCHA detected!");

            // Human solves CAPTCHA manually
            System.out.println("Please solve CAPTCHA manually.");

            // Wait for human verification
            Thread.sleep(30000);

            System.out.println("Continuing automation...");

        } finally {
            driver.quit();
        }
    }
}