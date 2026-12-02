import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.TimeoutException;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.time.Duration;

public class invalid {

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            // 1. Setup ChromeDriver
            WebDriverManager.chromedriver().setup();

            driver = new ChromeDriver();

            System.out.println("Chrome browser launched!");

            // 2. Maximize browser
            driver.manage().window().maximize();

            driver.manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(30));

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(25));

            // 3. Open GitHub login page
            driver.get("https://github.com/login");

            System.out.println("GitHub login page opened!");

            // 4. Enter invalid username
            WebElement username =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.id("login_field")));

            username.sendKeys("invalidtestuser123456");

            // 5. Enter incorrect password
            WebElement password =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.id("password")));

            password.sendKeys("wrong123");

            // 6. Click Sign in button
            WebElement signIn =
                    wait.until(ExpectedConditions.elementToBeClickable(
                            By.name("commit")));

            signIn.click();

            System.out.println("Login button clicked!");

            // 7. Wait for GitHub response
            try {

                WebElement errorMessage =
                        wait.until(ExpectedConditions.visibilityOfElementLocated(
                                By.id("js-flash-container")));

                String message = errorMessage.getText();

                System.out.println("GitHub Response: " + message);

                if (message.toLowerCase().contains(
                        "incorrect username or password")) {

                    System.out.println("Invalid Credentials Detected");
                    System.out.println("TEST CASE PASSED");

                } else {

                    System.out.println("Unexpected login response");
                    System.out.println("TEST CASE NEEDS REVIEW");
                }

            } catch (TimeoutException e) {

                System.out.println(
                        "Login error message was not detected within 25 seconds.");
                System.out.println(
                        "Check for CAPTCHA, rate limiting, or page changes.");
            }

            // 8. Create Screenshots folder
            File folder = new File("Screenshots");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // 9. Capture screenshot
            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // 10. Save screenshot
            File destination =
                    new File(folder, "Image2.png");

            FileUtils.copyFile(screenshot, destination);

            System.out.println("Screenshot Saved Successfully!");
            System.out.println("Location: " +
                    destination.getAbsolutePath());

            // 11. Keep browser open for 5 seconds
            Thread.sleep(5000);

        } catch (Exception e) {

            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();

        } finally {

            // 12. Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed!");
            }
        }
    }
}