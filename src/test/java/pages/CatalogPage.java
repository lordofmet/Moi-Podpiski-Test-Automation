package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Select;

public class CatalogPage extends BasePage {

    private By searchField = By.name("q");
    private By categoryDropdown = By.id("category");
    private By addFromCatalogButton = By.id("add_catalogue_subscription");

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public void enterSearchQuery(String query) {
        waitForElementVisibility(searchField).sendKeys(query);
    }

    public void pressEnterInSearchField() {
        driver.findElement(searchField).sendKeys(Keys.ENTER);
    }

    public WebElement getSubscriptionCard(String subscriptionName) {
        return waitForElementVisibility
                (By.xpath("//div[contains(@class, 'card')]//h3[contains(@class, 'card-title') and text()='" + subscriptionName + "']/ancestor::div[contains(@class, 'card')]"));
    }

    public MySubscriptionsPage clickAddButtonForSubscription(String subscriptionName) {
        getSubscriptionCard(subscriptionName).findElement(addFromCatalogButton).click();
        return new MySubscriptionsPage(driver);
    }

    public boolean isSubscriptionDisplayed(String name) {
        return !driver.findElements(
                By.xpath("//h3[contains(@class,'card-title') and normalize-space()='" + name + "']")
        ).isEmpty();
    }

    public void selectSubscriptionFilter(String filter) {
        Select dropdown = new Select(waitForElementVisibility(categoryDropdown));
        dropdown.selectByVisibleText(filter);
    }
}
