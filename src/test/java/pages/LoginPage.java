package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By loginButton = By.id("loginButton");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterEmail(String email) {
        waitForElementVisibility(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        waitForElementVisibility(passwordField).sendKeys(password);
    }

    public MainPage clickLoginButton() {
        waitForElementToBeClickable(loginButton).click();
        return new MainPage(driver);
    }

    public MainPage login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        return clickLoginButton();
    }
}
