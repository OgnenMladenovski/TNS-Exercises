package mk.ukim.finki.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class DashboardPage extends UiPage {
    private static final By TITLE = By.xpath("//h6[normalize-space()='Dashboard']");

    public DashboardPage(WebDriver driver) {
        super(driver);
        visible(TITLE);
    }

    public NavigationPage navigation() {
        return new NavigationPage(driver);
    }
}