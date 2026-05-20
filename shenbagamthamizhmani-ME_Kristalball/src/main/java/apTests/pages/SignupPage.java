package apTests.pages;

import apTests.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage {
    private WebDriver driver;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String name) {
        By nameField = By.xpath("//input[@placeholder='Type your name here...']");
        WaitUtils.waitForElementVisible(driver, nameField, 10).sendKeys(name);
    }

    public void enterEmail(String email) {
        By emailField = By.xpath("//input[@placeholder='Type your email here...']");
        WaitUtils.waitForElementVisible(driver, emailField, 10).sendKeys(email);
    }

    public void enterPassword(String password) {
        By passwordField = By.xpath("//input[@placeholder='Type your password here...']");
        WaitUtils.waitForElementVisible(driver, passwordField, 10).sendKeys(password);
    }

    public void confirmPassword(String password) {
        By confirmField = By.xpath("//input[@placeholder='Type your password here again...']");
        WaitUtils.waitForElementVisible(driver, confirmField, 10).sendKeys(password);
    }

    public void acceptPrivacy() {
        By checkbox = By.xpath("//input[@type='checkbox']");
        WaitUtils.waitForElementClickable(driver, checkbox, 10).click();
    }

    public void clickSignup() {
        By signupBtn = By.xpath("//p[normalize-space()='Signup']");
        WaitUtils.waitForElementClickable(driver, signupBtn, 10).click();
    }
}
