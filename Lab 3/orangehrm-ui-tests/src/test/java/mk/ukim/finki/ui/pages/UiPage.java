package mk.ukim.finki.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;

public abstract class UiPage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected UiPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(System.getProperty("waitSeconds", "15"))));
    }

    //Waiting for a visible element
    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    //Clears a field (if there is any text left) and types new text
    protected void type(By by, String value) {
        WebElement input = visible(by);
        Keys selectAll = Platform.getCurrent().is(Platform.MAC) ? Keys.COMMAND : Keys.CONTROL;
        input.sendKeys(Keys.chord(selectAll, "a"), Keys.DELETE);
        input.sendKeys(value);
    }

    //Clicking an element
    protected void click(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    //Waiting for loading spinner to be invisible
    protected void waitForLoading() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-loading-spinner")));
    }

    //Finding the form field (through label)
    protected static String group(String label) {
        return "//label[normalize-space()='" + label + "']/../..";
    }

    //Finding the input field (through label)
    protected static By input(String label) {
        return By.xpath(group(label) + "//input");
    }

    //Opening and selecting from a dropdown/listbox menu
    protected void choose(String label, String option) {
        click(By.xpath(group(label) + "//div[contains(@class,'oxd-select-text')]"));
        click(By.xpath("//div[@role='listbox']//div[@role='option'][normalize-space()='" + option + "']"));
    }

    //Selecting the first autocomplete suggestion
    protected void autocomplete(String label, String hint) {
        type(input(label), hint);
        click(By.xpath("//div[@role='listbox']//div[@role='option'][1][not(contains(.,'Searching'))]"));
    }

    //Finding the error message
    protected static By errorFor(String label) {
        return By.xpath(group(label) + "//span[contains(@class,'oxd-input-field-error-message')]");
    }
}