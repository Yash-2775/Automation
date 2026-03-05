package selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import selenium.utils.WaitUtils;

public class LoginPage {
    private WaitUtils waitUtils;

    // Locators
    private By usernameField = By.xpath("//input[@placeholder='User Name']");
    private By passwordField = By.xpath("//input[@placeholder='Password']");
    private By loginButton = By.id("loginValidate");

    public LoginPage(WebDriver driver) {
        this.waitUtils = new WaitUtils(driver);
    }

    public void login(String username, String password) {
        waitUtils.waitForElementVisible(usernameField).sendKeys(username);
        waitUtils.waitForElementVisible(passwordField).sendKeys(password);
        waitUtils.waitForElementClickable(loginButton).click();
    }
}
