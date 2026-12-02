package mk.ukim.finki.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class LoginPage extends UiPage {
    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
        visible(USERNAME);
    }

    public static LoginPage open(WebDriver driver, String baseUrl) {
        driver.get(baseUrl + "/web/index.php/auth/login");
        return new LoginPage(driver);
    }

    public DashboardPage loginAsAdmin() {
        type(USERNAME, "Admin");
        type(PASSWORD, "admin123");
        click(LOGIN);
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        return new DashboardPage(driver);
    }
}