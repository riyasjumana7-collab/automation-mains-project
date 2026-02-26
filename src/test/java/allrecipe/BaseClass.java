package allrecipe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

public class BaseClass {

        // ===== ThreadLocal Driver (parallel execution) =====
        private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
        private static ThreadLocal<WebDriverWait> wait = new ThreadLocal<>();
        private static ThreadLocal<Actions> actions = new ThreadLocal<>();

        // ===== Base URL =====
        public static final String BASE_URL = "https://www.allrecipes.com/";

        // ===== Getters =====
        public WebDriver getDriver() {
            return driver.get();
        }

        public WebDriverWait getWait() {
            return wait.get();
        }

        public Actions getActions() {
            return actions.get();
        }

        // ===== Setup =====
        @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {

        System.out.println("🚀 Launching " + browser + " | Thread: " + Thread.currentThread().getId());

        switch (browser.toLowerCase()) {

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                break;

            default:
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
        }

        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait.set(new WebDriverWait(getDriver(), Duration.ofSeconds(15)));
        actions.set(new Actions(getDriver()));

        getDriver().get(BASE_URL);
    }

        // ===== Teardown =====
        @AfterMethod(alwaysRun = true)
        public void tearDown() {
if (getDriver() != null) {
                getDriver().quit();
                driver.remove();
                wait.remove();
                actions.remove();

                System.out.println("🧹 Browser closed | Thread: " + Thread.currentThread().getId());
            }
        }

        // ===== Screenshot Utility (Listener uses this) =====
        public String takeScreenshot(String fileName) {

            try {
                File dir = new File("screenshots");
                if (!dir.exists()) dir.mkdirs();

                File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
                File dest = new File(dir, fileName + "_" + System.currentTimeMillis() + ".png");

                Files.copy(src.toPath(), dest.toPath());

                return dest.getAbsolutePath();

            } catch (IOException e) {
                return "Screenshot failed: " + e.getMessage();
            }
    
     }
    }

