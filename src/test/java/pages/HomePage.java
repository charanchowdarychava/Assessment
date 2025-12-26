package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By fromCity = By.name("fromPort");
    private By toCity = By.name("toPort");
    private By findFlightsBtn = By.xpath("//input[@value='Find Flights']");

    public void selectCities(String from, String to) {
        WaitUtils.waitForVisibility(driver, fromCity).sendKeys(from);
        WaitUtils.waitForVisibility(driver, toCity).sendKeys(to);
    }

    public void clickFindFlights() {
        WaitUtils.waitForClickable(driver, findFlightsBtn).click();
    }
}
