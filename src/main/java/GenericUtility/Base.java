package GenericUtility;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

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

    
    @BeforeClass
    public void launchBrowser() {

        downloadFilepath = System.getProperty("user.dir") + "/downloads";
        new File(downloadFilepath).mkdirs();

        ChromeOptions options = new ChromeOptions();

        String uniqueProfile = "C:/temp/chromeProfile_" + System.currentTimeMillis();
        options.addArguments("user-data-dir=" + uniqueProfile);

        // Disable Chrome password manager completely (NEW METHOD)
        options.addArguments("--disable-features=PasswordManagerEnabledForDomains");
        options.addArguments("--disable-features=PasswordManagerOnAuthentication");
        options.addArguments("--disable-features=CredentialProviders");

        // legacy disable (still good to keep)
        options.addArguments("--disable-features=PasswordManager,PasswordLeakDetection");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=SafetyCheck");
        options.addArguments("--disable-features=AutofillServerCommunication");

        // Disable notifications
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");

        // Preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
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

        driver.get("http://192.168.0.70:8080/buzz-demo/#/login");
    }

    // REUSABLE LOGIN METHOD FOR ALL MODULES
//    public void login(String username, String password) {
//        POM_Class.LoginScreen login = new POM_Class.LoginScreen(driver);
//        login.enterUsername(username);
//        login.enterPassword(password);
//        login.clickLogin();
//    }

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
