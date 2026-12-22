package parabank.testBase;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

//public class TestBase {
//    public static WebDriver driver;
//    public static Properties properties;
//
//
//    public TestBase() throws IOException {
//        System.setProperty("java.util.logging.config.file", "logging.properties");
//        properties=new Properties();
//        FileInputStream fis=new FileInputStream("src/main/java/parabank/configuration/config.properties");
//        properties.load(fis);
//    }
//
//
//    public static void launchBrowser()
//    {
//        System.setProperty("webdriver.chrome.driver", "src/main/java/parabank/driver/chromedriver.exe");
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//        driver.get(properties.getProperty("url"));   //from config.properties
//   }
//
//
//    public static void quitBrowser()
//    {
//            driver.quit();
//
//    }
//    public static byte[] captureScreenshot(String scenarioName) throws IOException {
//        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
//        String timestamp = LocalDateTime.now().format(formatter);
//
//        String screenshotPath = "src/main/java/parabank/screenshots/" + scenarioName + "_" + timestamp + ".png";
//        File outputFile = new File(screenshotPath);
//        outputFile.getParentFile().mkdirs();
//
//        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
//            fos.write(screenshot);
//        }
//        return screenshot;
//    }
//
//}


public class TestBase {
    public static WebDriver driver;
    public static Properties properties;

    // Constructor to load config file
    public TestBase() throws IOException {
        System.setProperty("java.util.logging.config.file", "logging.properties");
        properties = new Properties();
        FileInputStream fis = new FileInputStream("src/main/java/parabank/configuration/config.properties");
        properties.load(fis);
    }

    // ✅ Launch browser using Selenium Manager (no manual driver setup)
    public static void launchBrowser() {
        driver = new ChromeDriver();  // Selenium Manager auto-handles ChromeDriver version
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(properties.getProperty("url"));
    }

    // Quit browser
    public static void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Capture screenshot for failed scenarios
    public static byte[] captureScreenshot(String scenarioName) throws IOException {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String timestamp = LocalDateTime.now().format(formatter);

        String screenshotPath = "src/main/java/parabank/screenshots/" + scenarioName + "_" + timestamp + ".png";
        File outputFile = new File(screenshotPath);
        File parentDir = outputFile.getParentFile();
        // ✅ Safely create directories if they don't exist
        if (!parentDir.exists() && !parentDir.mkdirs()) {
            System.err.println("⚠️ Failed to create directory: " + parentDir.getAbsolutePath());
        }

        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            fos.write(screenshot);
        }
        return screenshot;
    }
}

