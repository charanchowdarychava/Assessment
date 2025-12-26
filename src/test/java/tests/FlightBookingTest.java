package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FlightsPage;
import pages.HomePage;
import utils.BrowserUtils;

public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlightAndPrintCheapestPrice() {

        HomePage homePage = new HomePage(driver);
        FlightsPage flightsPage = new FlightsPage(driver);

        homePage.selectCities("Boston", "London");
        homePage.clickFindFlights();

        flightsPage.printCheapestFlights();

        BrowserUtils.openGoogleInNewTab(driver);
        Assert.assertTrue(driver.getTitle().contains("Google"));
    }
}
