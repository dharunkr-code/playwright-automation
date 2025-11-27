package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WindowHandling {

    private WebDriver driver;
    private WebDriverWait wait;
    private String parentWindow;
    private static final Logger log = LoggerFactory.getLogger(WindowHandling.class);

    public WindowHandling(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.parentWindow = driver.getWindowHandle();
    }

    /** Create a new window or tab and switch to it */
    public void createNewWindow(WindowType type) {
        driver.switchTo().newWindow(type);
        log.info("Switched to new {}", type);
    }

    /** Switch back to parent window */
    public void switchToParent() {
        driver.switchTo().window(parentWindow);
        log.info("Switched back to parent window");
    }

    /** Close current window and return to parent */
    public void closeCurrentAndReturn() {
        driver.close();
        driver.switchTo().window(parentWindow);
        log.info("Closed current window and returned to parent.");
    }
}
