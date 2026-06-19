package com.cc.automation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.File;
import java.net.URL;
import java.net.MalformedURLException;
import java.util.Map;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.io.File;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver initializeDriver(String testCaseId, String scenarioName) {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("config/config.properties")) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }

        String executionEnvironment = System.getProperty("executionEnvironment", props.getProperty("executionEnvironment", "local"));
        System.out.println("Execution Environment is: " + executionEnvironment);
        System.setProperty("executionEnv", executionEnvironment);
        String os = props.getProperty("os", "windows").toLowerCase();
        String deviceName = props.getProperty("device", "Pixel 7");

        // Get browser from config.properties with fallback to browserName
        String browserName = System.getProperty("browser", props.getProperty("browser", props.getProperty("browserName", "chrome"))).toLowerCase();
        System.out.println("Browser selected: " + browserName);

        String browserVersion = props.getProperty("browserVersion", "latest");
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", props.getProperty("headless", "false")));
        String scenarioNameFinal = scenarioName != null ? scenarioName : System.getProperty("testName", props.getProperty("testName", "Mobile Test"));
        //String scenarioName = System.getProperty("testName", props.getProperty("testName", "Mobile Test"));

        // Prepare a default downloads path (used by local browsers)
        String downloadPath = System.getProperty("user.dir") + File.separator + "downloads";
        // expose to tests
        System.setProperty("download.dir", downloadPath);

        // LambdaTest execution
        if (executionEnvironment.equalsIgnoreCase("lambdatest")) {

            Dotenv dotenv = Dotenv.load();
            String username = dotenv.get("LT_USERNAME");
            String accessKey = dotenv.get("LT_ACCESS_KEY");
            if (username == null || accessKey == null) {
                throw new RuntimeException("LambdaTest credentials not set in .env file.");
            }

            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("browserName", browserName);
            caps.setCapability("platformName", props.getProperty("os", "Android"));
            caps.setCapability("browserVersion", browserVersion);

            Map<String, Object> ltOptions = new HashMap<>();
            ltOptions.put("deviceName", deviceName);
            ltOptions.put("osVersion", props.getProperty("osVersion", "13.0"));
            ltOptions.put("project", props.getProperty("projectName", "TripStacc"));
            ltOptions.put("build", props.getProperty("testName", "LambdaTest Build"));
            ltOptions.put("name", scenarioName);
            ltOptions.put("isRealMobile", true);
            ltOptions.put("tunnel", true);
            // Set testCaseId if present
            if (testCaseId != null && !testCaseId.isEmpty()) {
                ltOptions.put("testCaseId", new String[]{ testCaseId });
            }

            caps.setCapability("LT:Options", ltOptions);

            try {
                URL url = new URL("https://" + username + ":" + accessKey + "@mobile-hub.lambdatest.com/wd/hub");
                tlDriver.set(new RemoteWebDriver(url, caps));
            } catch (MalformedURLException e) {
                throw new RuntimeException("Invalid LambdaTest URL", e);
            }
        }

        // Local Execution
        else {
            WebDriver driver = null;

            switch (browserName) {

                // ---------- Chrome ----------
                case "chrome":
                    WebDriverManager.chromedriver().setup();

                    Map<String, Object> chromePrefs = new HashMap<>();
                    chromePrefs.put("download.default_directory", downloadPath);
                    chromePrefs.put("download.prompt_for_download", false);
                    chromePrefs.put("plugins.always_open_pdf_externally", true);
                    chromePrefs.put("autofill.credit_card_enabled", false);
                    chromePrefs.put("autofill.enabled", false);
                    chromePrefs.put("profile.password_manager_enabled", false);
                    chromePrefs.put("credentials_enable_service", false);

                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.setExperimentalOption("prefs", chromePrefs);

                    boolean isMobileEmulation = os.equals("android")
                            || deviceName.toLowerCase().contains("galaxy")
                            || deviceName.toLowerCase().contains("pixel");

                    if (isMobileEmulation) {
                        System.out.println("Launching Chrome in Mobile Emulation Mode for device: " + deviceName);
                        if (isHeadless) {
                            // Headless + mobileEmulation often produces blank screenshots on CI agents.
                            chromeOptions.addArguments(
                                    "--user-agent=Mozilla/5.0 (Linux; Android 13; SM-G950F) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36",
                                    "--window-size=412,915",
                                    "--force-device-scale-factor=2"
                            );
                            System.out.println("Headless CI: using mobile viewport + user-agent instead of mobileEmulation for reliable screenshots");
                        } else {
                            Map<String, String> mobileEmulation = new HashMap<>();
                            mobileEmulation.put("deviceName", deviceName);
                            chromeOptions.setExperimentalOption("mobileEmulation", mobileEmulation);
                        }
                    }

                    if (isHeadless) {
                        chromeOptions.addArguments(
                                "--headless=new",
                                "--disable-gpu",
                                "--no-sandbox",
                                "--disable-dev-shm-usage",
                                "--run-all-compositor-stages-before-draw",
                                "--disable-backgrounding-occluded-windows",
                                "--disable-renderer-backgrounding",
                                "--force-color-profile=srgb"
                        );
                        if (!isMobileEmulation) {
                            chromeOptions.addArguments("--window-size=1920,1080");
                        }
                        System.out.println("Running Chrome in Headless Mode");
                    } else {
                        System.out.println("Running Chrome in Headed Mode");
                    }

                    driver = new ChromeDriver(chromeOptions);
                    if (isHeadless && isMobileEmulation) {
                        try {
                            driver.manage().window().setSize(new Dimension(412, 915));
                        } catch (Exception ignored) {
                        }
                    } else if (isHeadless) {
                        try {
                            driver.manage().window().setSize(new Dimension(1920, 1080));
                        } catch (Exception ignored) {
                        }
                    } else if (!(os.equals("android") || deviceName.toLowerCase().contains("galaxy") || deviceName.toLowerCase().contains("pixel"))) {
                        try { driver.manage().window().maximize(); } catch (Exception ignored) {}
                    }
                    break;

                // ---------- Firefox ----------
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions ffOptions = new FirefoxOptions();

                    // Map download prefs for firefox
                    ffOptions.addPreference("browser.download.folderList", 2);
                    ffOptions.addPreference("browser.download.dir", downloadPath);
                    ffOptions.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf,application/octet-stream,application/x-pdf");
                    ffOptions.addPreference("pdfjs.disabled", true); // disable built-in pdf viewer

                    // Disable autofill / signon where available
                    ffOptions.addPreference("signon.rememberSignons", false);
                    ffOptions.addPreference("extensions.formautofill.available", false);
                    ffOptions.addPreference("extensions.formautofill.creditCards.available", false);

                    if (os.equals("android") || deviceName.toLowerCase().contains("galaxy") || deviceName.toLowerCase().contains("pixel")) {
                        System.out.println("Launching Firefox in Mobile Emulation Mode for device: " + deviceName);
                        ffOptions.addPreference("general.useragent.override",
                                "Mozilla/5.0 (Linux; Android 13; " + deviceName + ") AppleWebKit/537.36 (KHTML, like Gecko) Chrome/118.0.0.0 Mobile Safari/537.36");
                    }

                    if (isHeadless) {
                        ffOptions.addArguments("--headless");
                        System.out.println("Running Firefox in Headless Mode");
                    }

                    driver = new FirefoxDriver(ffOptions);

                    if (os.equals("android") || deviceName.toLowerCase().contains("galaxy") || deviceName.toLowerCase().contains("pixel")) {
                        driver.manage().window().setSize(new Dimension(485, 642));
                    } else {
                        try { driver.manage().window().maximize(); } catch (Exception ignored) {}
                    }

                    break;

                // ---------- Edge ----------
                case "edge":
                    try {
                        String edgeDriverPath = System.getProperty("user.dir") + "/drivers/msedgedriver.exe";
                        System.setProperty("webdriver.edge.driver", edgeDriverPath);

                        EdgeOptions edgeOptions = new EdgeOptions();

                        // Reuse Chrome-style prefs for Chromium-based Edge
                        Map<String, Object> edgePrefs = new HashMap<>();
                        edgePrefs.put("download.default_directory", downloadPath);
                        edgePrefs.put("download.prompt_for_download", false);
                        edgePrefs.put("plugins.always_open_pdf_externally", true);
                        edgePrefs.put("autofill.credit_card_enabled", false);
                        edgePrefs.put("autofill.enabled", false);
                        edgePrefs.put("profile.password_manager_enabled", false);
                        edgePrefs.put("credentials_enable_service", false);

                        edgeOptions.setExperimentalOption("prefs", edgePrefs);

                        if (os.equals("android") || deviceName.toLowerCase().contains("galaxy") || deviceName.toLowerCase().contains("pixel")) {
                            System.out.println("Launching Edge in Mobile Emulation Mode for device: " + deviceName);
                            Map<String, String> mobileEmulation = new HashMap<>();
                            mobileEmulation.put("deviceName", deviceName);
                            edgeOptions.setExperimentalOption("mobileEmulation", mobileEmulation);
                        }
                        if (isHeadless) {
                            edgeOptions.addArguments("--headless=new", "--disable-gpu");
                            System.out.println("Running Edge in Headless Mode");
                        } else {
                            System.out.println("Running Edge in Headed Mode");
                        }

                        driver = new EdgeDriver(edgeOptions);

                        if (!(os.equals("android") || deviceName.toLowerCase().contains("galaxy") || deviceName.toLowerCase().contains("pixel"))) {
                            try { driver.manage().window().maximize(); } catch (Exception ignored) {}
                        }
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to initialize Edge browser: " + e.getMessage(), e);
                    }
                    break;

                // ---------- Safari ----------
                case "safari":
                    if (System.getProperty("os.name").toLowerCase().contains("mac")) {
                        driver = new SafariDriver();
                        System.out.println("Launching Safari Browser");
                    } else {
                        throw new RuntimeException("Safari is supported only on macOS.");
                    }
                    break;

                default:
                    throw new RuntimeException("Unsupported browser: " + browserName);
            }

            tlDriver.set(driver);
        }

        return getDriver();
    }

    public static WebDriver getDriver() {

        return tlDriver.get();
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            tlDriver.remove();
        }
    }
}
