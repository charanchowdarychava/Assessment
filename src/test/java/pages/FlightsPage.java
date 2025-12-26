package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FlightsPage {

    WebDriver driver;

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    private By prices = By.xpath("//table/tbody/tr/td[6]");

    public void printCheapestFlights() {

        WaitUtils.waitForVisibility(driver, prices);

        List<WebElement> priceElements = driver.findElements(prices);
        List<Double> priceList = new ArrayList<>();

        for (WebElement price : priceElements) {
            priceList.add(Double.parseDouble(price.getText().replace("$", "")));
        }

        Collections.sort(priceList);

        System.out.println("Cheapest Flight Price: $" + priceList.get(0));
        System.out.println("Second Cheapest Flight Price: $" + priceList.get(1));
    }
}
