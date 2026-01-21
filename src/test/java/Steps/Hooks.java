
package Steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp(Scenario scenario) {
        String browser = System.getProperty("browser", "edge").toLowerCase();

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.amazon.in/");
        System.out.println("Opened Amazon.in for scenario: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed() && driver != null) {
                // Attach screenshot to Cucumber report
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");

                // Also save PNG on disk
                File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
                String safeScenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9-_\\.]", "_");

                File targetDir = new File("target/screenshots");
                if (!targetDir.exists()) targetDir.mkdirs();

                File destFile = new File(targetDir, safeScenarioName + "_" + timeStamp + ".png");
                Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Saved failure screenshot: " + destFile.getAbsolutePath());
                System.out.println("DEBUG URL: " + driver.getCurrentUrl());
            }
        } catch (IOException ioe) {
            System.err.println("Failed to save screenshot: " + ioe.getMessage());
        } catch (Exception e) {
            System.err.println("Error during screenshot capture: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
