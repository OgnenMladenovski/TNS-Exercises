package mk.ukim.finki.ui.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class SystemUsersPage extends UiPage {
    private static final By TITLE = By.xpath("//h5[normalize-space()='System Users']");
    private static final By RECORDS = By.xpath("//span[contains(normalize-space(),'Record')]");
    private static final By ADD = By.xpath("//button[normalize-space()='Add']");
    private static final By SEARCH = By.xpath("//button[normalize-space()='Search']");
    private static final By RESET = By.xpath("//button[normalize-space()='Reset']");
    private static final By ROWS = By.cssSelector(".oxd-table-body .oxd-table-card");
    private static final By TOAST = By.cssSelector(".oxd-toast .oxd-text--toast-message");

    public SystemUsersPage(WebDriver driver) {
        super(driver);
        visible(TITLE);
        waitForLoading();
    }

    public static SystemUsersPage open(WebDriver driver, String baseUrl) {
        driver.get(baseUrl + "/web/index.php/admin/viewSystemUsers");
        return new SystemUsersPage(driver);
    }

    public String recordsFound() {
        return visible(RECORDS).getText().trim();
    }

    public AddUserPage addUser() {
        click(ADD);
        return new AddUserPage(driver);
    }

    public SystemUsersPage filterUsername(String username) {
        type(input("Username"), username);
        return this;
    }

    public SystemUsersPage search() {
        WebElement oldRecords = visible(RECORDS);
        click(SEARCH);
        wait.until(ExpectedConditions.stalenessOf(oldRecords));
        waitForLoading();
        return this;
    }

    public SystemUsersPage filterRole(String role) {
        choose("User Role", role);
        return this;
    }

    public SystemUsersPage filterStatus(String status) {
        choose("Status", status);
        return this;
    }

    public SystemUsersPage reset() {
        WebElement oldRecords = visible(RECORDS);
        click(RESET);
        wait.until(ExpectedConditions.stalenessOf(oldRecords));
        waitForLoading();
        return this;
    }

    public String usernameFilter() {
        return visible(input("Username")).getDomProperty("value");
    }

    public String roleFilter() {
        return visible(By.xpath(group("User Role") + "//div[contains(@class,'oxd-select-text-input')]")).getText();
    }

    public List<String> usernames() {
        return column(2);
    }

    public List<String> roles() {
        return column(3);
    }

    public List<String> rowFor(String username) {
        WebElement row = row(username);
        return List.of(cell(row, 2), cell(row, 3), cell(row, 5));
    }

    public DeleteDialog delete(String username) {
        row(username).findElement(By.cssSelector(".bi-trash")).click();
        return new DeleteDialog(driver);
    }

    public String toast() {
        return visible(TOAST).getText();
    }

    public void deleteIfPresent(String username) {
        filterUsername(username).search();
        if (usernames().contains(username)) {
            delete(username).confirm();
        }
    }

    private WebElement row(String username) {
        return visible(By.xpath("//div[contains(@class,'oxd-table-card')]"
                + "[.//div[@role='cell'][2][normalize-space()='" + username + "']]"));
    }

    private List<String> column(int index) {
        return driver.findElements(ROWS).stream().map(row -> cell(row, index)).toList();
    }

    private static String cell(WebElement row, int index) {
        return row.findElement(By.xpath(".//div[@role='cell'][" + index + "]")).getText().trim();
    }
}