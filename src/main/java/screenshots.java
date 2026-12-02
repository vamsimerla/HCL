import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class screenshots {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            // 1. Open browser and website
            driver.manage().window().maximize();
            driver.get("https://www.instagram.com");

            // 2. Capture screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // 3. Create actual folder
            File actualFolder = new File("actual");

            if (!actualFolder.exists()) {
                actualFolder.mkdirs();
            }

            // 4. Save screenshot inside actual folder
            File actualFile = new File(actualFolder, "google.png");

            FileHandler.copy(source, actualFile);

            System.out.println("Screenshot captured successfully!");
            System.out.println("Saved at: " + actualFile.getAbsolutePath());

            // 5. Locate expected screenshot
            File expectedFile = new File("expected/google.png");

            if (!expectedFile.exists()) {
                System.out.println("Reference screenshot not found!");
                return;
            }

            // 6. Read both images
            BufferedImage expected = ImageIO.read(expectedFile);
            BufferedImage actualImage = ImageIO.read(actualFile);

            if (expected == null || actualImage == null) {
                System.out.println("ERROR: Unable to read image!");
                return;
            }

            // 7. Compare image dimensions
            if (expected.getWidth() != actualImage.getWidth()
                    || expected.getHeight() != actualImage.getHeight()) {

                System.out.println("FAIL: Image dimensions differ!");
                return;
            }

            // 8. Compare pixels
            boolean match = true;

            for (int y = 0; y < expected.getHeight(); y++) {

                for (int x = 0; x < expected.getWidth(); x++) {

                    if (expected.getRGB(x, y)
                            != actualImage.getRGB(x, y)) {

                        match = false;
                        break;
                    }
                }

                if (!match) {
                    break;
                }
            }

            // 9. Display comparison result
            if (match) {
                System.out.println("PASS: Screenshots match!");
            } else {
                System.out.println("FAIL: Visual differences found!");
            }

        } finally {

            // 10. Close browser
            driver.quit();

        }
    }
}