package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EditSubscriptionPage extends BasePage {

    private By nameField = By.name("name");
    private By priceField = By.name("price");
    private By submitButton = By.xpath("//button[@type='submit' and text()='Сохранить']");

    public EditSubscriptionPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        WebElement element = waitForElementVisibility(nameField);
        element.clear();
        element.sendKeys(name);
    }

    public void enterPrice(String price) {
        WebElement element = waitForElementVisibility(priceField);
        element.clear();
        element.sendKeys(price);
    }

    public MySubscriptionsPage clickSaveButton() {
        waitForElementToBeClickable(submitButton).click();
        return new MySubscriptionsPage(driver);
    }
}
