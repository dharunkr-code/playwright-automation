package GenericUtility;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

public class Base {

    public static WebDriver driver;
    public static String downloadFilepath;

    @BeforeSuite
    public void startSuiteRecording() {
        try {
            VideoRecorderUtility.startRecording("FullTestSuiteVideo");
        } catch (Exception e) {
            System.out.println("Video recording failed: " + e.getMessage());
        }
    }
    
    @BeforeTest
    public void resetForNewTest() {
        if (driver != null) {
            resetBrowserState();   // reset browser before second user
        }
    }

    @BeforeClass
    public void launchBrowser() {

        downloadFilepath = System.getProperty("user.dir") + "/downloads";
        new File(downloadFilepath).mkdirs();
        
        

        ChromeOptions options = new ChromeOptions();

        // Disable password manager + security alerts
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-features=PasswordManagerOnAuthentication");
        options.addArguments("--disable-features=PasswordManagerEnabledForDomains");
        options.addArguments("--disable-features=CredentialProviders");
        options.addArguments("--disable-features=SafetyCheck");
        options.addArguments("--disable-features=AutofillServerCommunication");
        options.addArguments("--disable-features=SafeBrowsing");
        options.addArguments("--disable-features=SafeBrowsingEnhancedProtection");
        options.addArguments("--disable-features=SafeBrowsingSecurityEventReporting");
        options.addArguments("--disable-features=EncryptedClientHello");
        options.addArguments("--disable-features=AdvancedProtectionAllowed");
        options.addArguments("--disable-features=SecurityKeyAttestationPrompt");
        
        options.addArguments("--disable-features=AutofillAssistant");
        options.addArguments("--disable-features=PasswordsWeaknessCheck");
        options.addArguments("--disable-features=SafetyCheck");

        // Disable common popups
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        
     // Disable Chrome first run behavior
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");

        // Disable password manager + leak warnings
        
        options.addArguments("--disable-features=PasswordCheck");
        
        options.addArguments("--disable-features=PasswordManagerRedesign");

        // Disable popups
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");

        // Chrome preferences
        Map<String, Object> prefs = new HashMap<>();
//        prefs.put("credentials_enable_service", false);
//        prefs.put("profile.password_manager_enabled", false);
//        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("password_manager_enabled", false);
        prefs.put("password_leak_detection_enabled", false);
        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);


        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        if (isHeadless) {
            options.addArguments("--headless=new", "--disable-gpu", "--window-size=1920,1080");
        }else {
        	System.out.println("--Headed mode");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
        } catch (Exception ignored) {}
        
        ConfigReader.loadProperties();
        driver.get(ConfigReader.get("app.url"));
    }

 // ----------------------------------------------------------
    //  RESET METHOD — This is the correct place
    // ----------------------------------------------------------
    public void resetBrowserState() {
        try {
            driver.manage().deleteAllCookies();

            ((JavascriptExecutor) driver).executeScript("window.sessionStorage.clear();");
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");

            ((JavascriptExecutor) driver).executeScript(
                "indexedDB.databases().then(dbs => { dbs.forEach(db => indexedDB.deleteDatabase(db.name)); });"
            );

        } catch (Exception e) {
            System.out.println("Browser state reset failed: " + e.getMessage());
        }

        // Load login page again
        driver.navigate().to("http://192.168.0.70:8080/buzz-demo/#/login");
    }
    //--------------------------------------------------------------------------

    @AfterClass
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @AfterSuite
    public void stopSuiteRecording() {
        try {
            VideoRecorderUtility.stopRecording();
        } catch (Exception e) {
            System.out.println("Stop recording failed: " + e.getMessage());
        }
    }
}
