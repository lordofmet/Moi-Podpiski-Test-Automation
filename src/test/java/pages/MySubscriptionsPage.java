package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MySubscriptionsPage extends BasePage {

    private By editButton = By.xpath(".//a[normalize-space()='Edit']");

    private By deleteButton = By.xpath(".//button[normalize-space()='Delete']");

    public MySubscriptionsPage(WebDriver driver) {
        super(driver);
    }

    public WebElement getSubscriptionCardByName(String name) {
        return waitForElementVisibility(
                By.xpath("//h3[normalize-space()='" + name + "']/ancestor::div[contains(@class,'card')]")
        );
    }

    public EditSubscriptionPage clickEditButton(String subscriptionName) {
        getSubscriptionCardByName(subscriptionName).findElement(editButton).click();
        return new EditSubscriptionPage(driver);
    }

    public MySubscriptionsPage clickDeleteButton(String subscriptionName) {
        getSubscriptionCardByName(subscriptionName).findElement(deleteButton).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept(); // нажимаем ОК

        return new MySubscriptionsPage(driver);
    }

    public boolean isSubscriptionDisplayed(String name) {
        return !driver.findElements(
                By.xpath("//h3[contains(@class,'card-title') and normalize-space()='" + name + "']")
        ).isEmpty();
    }

    public boolean isSubscriptionUpdated(String name, String price) {

        WebElement card = getSubscriptionCardByName(name);

        String actualName = card.findElement(By.cssSelector(".card-title")).getText();
        String actualPrice = card.findElement(By.cssSelector(".card-price")).getText();

        return actualName.equals(name) && actualPrice.contains(price);
    }
}
