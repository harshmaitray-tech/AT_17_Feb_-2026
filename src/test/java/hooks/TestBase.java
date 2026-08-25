package hooks;

import base.WebTestBase;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.ForgotPasswordPage;
import pages.HomePage;
import pages.LoginPage;
import pages.OnboardingPage;

import java.io.IOException;

public class TestBase extends WebTestBase {

    public LoginPage loginPage;
    public OnboardingPage onboardingPage;
    public ForgotPasswordPage forgotPasswordPage;
    public HomePage homePage;

    @Before
    public void setup() throws IOException {
        initialization();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        onboardingPage = new OnboardingPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
    }

    @After
    public void tearDown(){
        driver.close();
    }
}
