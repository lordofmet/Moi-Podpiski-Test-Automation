package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AddSubscriptionPage extends BasePage {

    private By nameField = By.name("name");
    private By categoryField = By.name("category");
    private By descriptionField = By.name("description");
    private By priceField = By.name("price");
    private By startDateField = By.name("start_date");
    private By periodicityDropdown = By.name("periodicity");
    private By submitButton = By.id("submit_manual_subscription_button");

    public AddSubscriptionPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        waitForElementVisibility(nameField).sendKeys(name);
    }

    public void enterCategory(String category) {
        waitForElementVisibility(categoryField).sendKeys(category);
    }

    public void enterDescription(String description) {
        waitForElementVisibility(descriptionField).sendKeys(description);
    }

    public void enterPrice(String price) {
        waitForElementVisibility(priceField).sendKeys(price);
    }

    public void enterStartDate(String date) {
        waitForElementVisibility(startDateField).sendKeys(date);
    }

    public void selectPeriodicity(String periodicity) {
        Select dropdown = new Select(waitForElementVisibility(periodicityDropdown));
        dropdown.selectByVisibleText(periodicity);
    }

    public void clickAddButton() {
        waitForElementToBeClickable(submitButton).click();
    }

    public String getPriceValidationMessage() {
        WebElement price = waitForElementVisibility(priceField);
        return price.getAttribute("validationMessage");
    }

}
