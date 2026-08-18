package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    private By catalogLink = By.id("nav_catalogue");
    private By mySubscriptionsLink = By.id("nav_my_subscriptions");
    private By settingsLink = By.id("nav_settings");
    private By addManualSubscriptionButton = By.id("add_manual_subscription_button");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public CatalogPage clickCatalogLink() {
        waitForElementToBeClickable(catalogLink).click();
        return new CatalogPage(driver);
    }

    public MySubscriptionsPage clickMySubscriptionsLink() {
        waitForElementToBeClickable(mySubscriptionsLink).click();
        return new MySubscriptionsPage(driver);
    }

    public SettingsPage clickSettingsLink() {
        waitForElementToBeClickable(settingsLink).click();
        return new SettingsPage(driver);
    }

    public AddSubscriptionPage clickAddManualSubscriptionButton() {
        waitForElementToBeClickable(addManualSubscriptionButton).click();
        return new AddSubscriptionPage(driver);
    }
}
