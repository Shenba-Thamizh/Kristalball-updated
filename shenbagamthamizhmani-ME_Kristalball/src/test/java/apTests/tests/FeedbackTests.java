package apTests.tests;

import apTests.base.BaseTest;
import apTests.pages.LandingPage;
import apTests.pages.SignupPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FeedbackTests extends BaseTest {

    private LandingPage landingPage;
    private SignupPage signupPage;

    @BeforeMethod
    public void initPages() {
        landingPage = new LandingPage(driver);
        signupPage = new SignupPage(driver);
    }

    @Test(enabled = false)
    public void testSignupFlow() {
        landingPage.clickGetStarted();
        landingPage.clickWhisky();
        landingPage.clickDontHaveAccount();

        signupPage.enterName(config.getProperty("name"));
        signupPage.enterEmail(config.getProperty("email"));
        signupPage.enterPassword(config.getProperty("password"));
        signupPage.confirmPassword(config.getProperty("password"));
        signupPage.acceptPrivacy();
        signupPage.clickSignup();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("feedback"),
            "Expected URL to contain 'feedback' but was: " + currentUrl);
    }
}
