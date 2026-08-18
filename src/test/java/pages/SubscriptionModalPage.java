package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SubscriptionModalPage extends BasePage {

    private By firstBillingDateField = By.id("modalFirstBillingDate");
    private By frequencyDropdown = By.id("modalSubscriptionFrequency");
    private By confirmAddButton = By.id("modalConfirmAddSubscription");

    public SubscriptionModalPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstBillingDate(String date) {
        waitForElementVisibility(firstBillingDateField).sendKeys(date);
    }

    public void selectFrequency(String frequency) {
        Select dropdown = new Select(waitForElementVisibility(frequencyDropdown));
        dropdown.selectByVisibleText(frequency);
    }

    public void clickConfirmAddButton() {
        waitForElementToBeClickable(confirmAddButton).click();
    }
}
