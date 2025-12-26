package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static final int TIMEOUT = 10;
    private static final int VISUAL_DELAY_MS = 2000;

    private static void visualDelay() {
        try {
            Thread.sleep(VISUAL_DELAY_MS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        visualDelay();
        return element;
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        visualDelay();
        return element;
    }
}
