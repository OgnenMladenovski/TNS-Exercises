package mk.ukim.finki.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class DeleteDialog extends UiPage {
    private static final By DIALOG = By.cssSelector(".oxd-dialog-sheet");
    private static final By CONFIRM = By.xpath("//button[normalize-space()='Yes, Delete']");
    private static final By CANCEL = By.xpath("//button[normalize-space()='No, Cancel']");

    public DeleteDialog(WebDriver driver) {
        super(driver);
        visible(DIALOG);
    }

    public SystemUsersPage confirm() {
        click(CONFIRM);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(DIALOG));
        return new SystemUsersPage(driver);
    }

    public SystemUsersPage cancel() {
        click(CANCEL);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(DIALOG));
        return new SystemUsersPage(driver);
    }
}