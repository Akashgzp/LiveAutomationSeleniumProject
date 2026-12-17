package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By storeLogoLink = By.cssSelector("#logo a");
    private final By searchInput = By.name("search");
    private final By topNavigationMenu = By.id("menu");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isStoreLogoDisplayed() {
        return isDisplayed(storeLogoLink);
    }

    public boolean isSearchBarDisplayed() {
        return isDisplayed(searchInput);
    }

    public boolean isTopMenuDisplayed() {
        return isDisplayed(topNavigationMenu);
    }
}
