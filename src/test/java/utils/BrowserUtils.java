package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowserUtils {

    public static void openGoogleInNewTab(WebDriver driver) {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.google.com");
    }
}
