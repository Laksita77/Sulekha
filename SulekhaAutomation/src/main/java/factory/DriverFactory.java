//package factory;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.edge.EdgeOptions;
//
//import java.time.Duration;
//
//public class DriverFactory {
//
//    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
//
//    public static WebDriver init_driver() {
//        if (tlDriver.get() == null) {
//            String browser = System.getProperty("browser", "chrome").toLowerCase();
//            boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
//
//            WebDriver driver;
//
//            switch (browser) {
//                case "edge": {
//                    EdgeOptions options = new EdgeOptions();
//                    if (headless) {
//                        options.addArguments("--headless=new", "--disable-gpu");
//                    }
//                    driver = new EdgeDriver(options);
//                    break;
//                }
//                case "chrome":
//                default: {
//                    ChromeOptions options = new ChromeOptions();
//                    if (headless) {
//                        options.addArguments("--headless=new", "--disable-gpu");
//                    }
//                    driver = new ChromeDriver(options);
//                    break;
//                }
//            }
//
//            tlDriver.set(driver);
//            driver.manage().window().maximize();
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//            driver.get("https://www.sulekha.com/");
//        }
//        return tlDriver.get();
//    }
//
//    public static WebDriver getDriver() {
//        return tlDriver.get();
//    }
//
//    public static void quitDriver() {
//        WebDriver driver = tlDriver.get();
//        if (driver != null) {
//            try {
//                driver.quit();
//            } finally {
//                tlDriver.remove(); // important so next scenario re-initializes
//            }
//        }
//    }
//}


package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import utils.ConfigReader;

import java.time.Duration;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver init_driver() {
        if (tlDriver.get() == null) {

            String browser = ConfigReader.get("browser");
            boolean headless = ConfigReader.getBoolean("headless", false);

            // allow override via -Dbrowser=edge, -Dheadless=true
            browser = System.getProperty("browser", browser).toLowerCase();
            headless = Boolean.parseBoolean(System.getProperty("headless", String.valueOf(headless)));

            WebDriver driver;

            switch (browser) {
                case "edge": {
                    String path = System.getProperty("user.dir") + "/drivers/msedgedriver.exe";
                    System.setProperty("webdriver.edge.driver", path);
                    driver = new EdgeDriver();
                    break;
                }
                case "chrome":
                default: {
                    ChromeOptions options = new ChromeOptions();
                    if (headless) options.addArguments("--headless=new", "--disable-gpu");
                    driver = new ChromeDriver(options);
                    break;
                }
            }

            tlDriver.set(driver);

            driver.manage().window().maximize();

            int implicitWait = ConfigReader.getInt("implicit.wait.seconds", 10);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

            driver.get(ConfigReader.get("base.url"));
        }

        return tlDriver.get();
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                tlDriver.remove();
            }
        }
    }
}
