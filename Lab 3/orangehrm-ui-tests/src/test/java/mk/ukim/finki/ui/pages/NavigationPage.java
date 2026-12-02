package mk.ukim.finki.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class NavigationPage extends UiPage {
    private static final By ADMIN = By.cssSelector("a[href*='/admin/viewAdminModule']");

    public NavigationPage(WebDriver driver) {
        super(driver);
    }

    public SystemUsersPage admin() {
        click(ADMIN);
        return new SystemUsersPage(driver);
    }
}