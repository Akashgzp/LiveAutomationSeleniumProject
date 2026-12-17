package tests;

import base.BaseTest;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSmokeTest extends BaseTest {

    @Test(description = "Verify TutorialsNinja Your Store home page loads with expected title and core UI elements")
    public void verifyHomePageLoadsSuccessfully() {
        HomePage homePage = new HomePage(driver);

        String actualTitle = homePage.getPageTitle();
        Assert.assertEquals(actualTitle, "Your Store", "Home page title mismatch!");
        Assert.assertTrue(homePage.isStoreLogoDisplayed(), "Store logo is not displayed on Home Page!");
        Assert.assertTrue(homePage.isSearchBarDisplayed(), "Search input bar is not displayed on Home Page!");
        Assert.assertTrue(homePage.isTopMenuDisplayed(), "Top category navigation menu is not displayed!");
    }
}
