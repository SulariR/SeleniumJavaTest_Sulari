package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.getWebSiteName();
        homePage.clickSignIn();
        LoginPage loginPage = new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        loginPage.enterUserName("srprem@gmail.com");
        loginPage.enterPassword("srpremTest");
        loginPage.clickLoginButton();
    }

}
