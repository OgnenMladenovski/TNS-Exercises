package mk.ukim.finki.ui.pages;

import mk.ukim.finki.ui.support.UserData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class AddUserPage extends UiPage {
    private static final By TITLE = By.xpath("//h6[normalize-space()='Add User']");
    private static final By SAVE = By.xpath("//button[normalize-space()='Save']");
    private static final By CANCEL = By.xpath("//button[normalize-space()='Cancel']");

    public AddUserPage(WebDriver driver) {
        super(driver);
        visible(TITLE);
        waitForLoading();
    }

    public AddUserPage fill(UserData user) {
        choose("User Role", user.role());
        autocomplete("Employee Name", user.employeeHint());
        choose("Status", user.status());
        type(input("Username"), user.username());
        type(input("Password"), user.password());
        type(input("Confirm Password"), user.confirmPassword());
        return this;
    }

    public SystemUsersPage saveValid() {
        click(SAVE);
        wait.until(ExpectedConditions.urlContains("/admin/viewSystemUsers"));
        return new SystemUsersPage(driver);
    }

    public AddUserPage saveInvalid() {
        click(SAVE);
        return this;
    }

    public SystemUsersPage cancel() {
        click(CANCEL);
        return new SystemUsersPage(driver);
    }

    public String error(String label) {
        return visible(errorFor(label)).getText();
    }

    public boolean showsError(String label, String message) {
        return wait.until(ExpectedConditions.textToBe(errorFor(label), message));
    }
}