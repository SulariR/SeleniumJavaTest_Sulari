package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    private By navBar_WebSiteName = By.className("navbar-brand");
    private By navBar_SignIn = By.linkText("Sign in");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void getWebSiteName() {
        System.out.println("Name of the test WebSite: " + driver.findElement(navBar_WebSiteName).getAttribute("title"));
    }

    public void clickSignIn() {
        driver.findElement(navBar_SignIn).click();
    }

}
