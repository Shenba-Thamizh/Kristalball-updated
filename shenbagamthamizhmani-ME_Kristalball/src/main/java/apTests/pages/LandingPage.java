package apTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import apTests.utils.WaitUtils;   

public class LandingPage {
    private WebDriver driver;

    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickGetStarted() {
        By getStartedBtn = By.xpath("//div[text()='Get started']");
        WaitUtils.waitForElementClickable(driver, getStartedBtn, 10).click();
    }

    public void clickWhisky() {
        By whiskyBtn = By.xpath("//div[text()='Whisky']");
        WaitUtils.waitForElementClickable(driver, whiskyBtn, 10).click();
    }

    public void clickDontHaveAccount() {
        By dontHaveAccountBtn = By.xpath("//div[@class='text-[13px]']");
        WaitUtils.waitForElementClickable(driver, dontHaveAccountBtn, 10).click();
    }
    
}
