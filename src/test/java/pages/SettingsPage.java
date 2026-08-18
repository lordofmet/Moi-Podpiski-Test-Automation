package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SettingsPage extends BasePage {

    private By notifyBeforeDaysDropdown = By.id("notify_before_days");
    private By notifyEnabledCheckbox = By.name("notify_enabled");
    private By saveSettingsButton = By.xpath("//button[@type='submit' and text()='Сохранить']");

    public SettingsPage(WebDriver driver) {
        super(driver);
    }

    public void selectNotificationTime(String time) {
        Select dropdown = new Select(waitForElementVisibility(notifyBeforeDaysDropdown));
        dropdown.selectByVisibleText(time);
    }

    public void setEnableNotifications(boolean enable) {
        WebElement checkbox = waitForElementVisibility(notifyEnabledCheckbox);
        if (enable != checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void clickSaveSettingsButton() {
        waitForElementToBeClickable(saveSettingsButton).click();
    }

    public String getSelectedNotificationTime() {
        Select dropdown = new Select(waitForElementVisibility(notifyBeforeDaysDropdown));
        return dropdown.getFirstSelectedOption().getText();
    }

    public boolean isNotificationsEnabled() {
        return waitForElementVisibility(notifyEnabledCheckbox).isSelected();
    }

    public boolean isNotificationsDisabled() {
        return !waitForElementVisibility(notifyEnabledCheckbox).isSelected();
    }
}
