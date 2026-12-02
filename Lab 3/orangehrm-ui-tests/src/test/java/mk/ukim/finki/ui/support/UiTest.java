package mk.ukim.finki.ui.support;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import mk.ukim.finki.ui.pages.LoginPage;
import mk.ukim.finki.ui.pages.SystemUsersPage;

public abstract class UiTest {
    protected WebDriver driver;
    protected final String baseUrl = System.getProperty("baseUrl", "https://opensource-demo.orangehrmlive.com").replaceAll("/+$", "");

    private final List<String> createdUsers = new ArrayList<>();

    @RegisterExtension
    final TestExecutionExceptionHandler evidence = (context, failure) -> {
        if (driver != null) {
            try {
                Path folder = Path.of("target", "ui-failures", context.getRequiredTestClass().getSimpleName() + "-" + context.getRequiredTestMethod().getName() + "-" + System.nanoTime());
                Files.createDirectories(folder);
                Files.write(folder.resolve("page.png"), ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
                Files.writeString(folder.resolve("page.html"), driver.getPageSource());
                Files.writeString(folder.resolve("url.txt"), driver.getCurrentUrl());
            } catch (Exception captureFailure) {
                failure.addSuppressed(captureFailure);
            }
        }
        throw failure;
    };

    @BeforeEach
    void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--lang=en-US", "--disable-dev-shm-usage");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().setSize(new Dimension(1365, 900));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    protected SystemUsersPage openSystemUsers() {
        return LoginPage.open(driver, baseUrl).loginAsAdmin().navigation().admin();
    }

    protected UserData created(UserData user) {
        createdUsers.add(user.username());
        return user;
    }

    protected SystemUsersPage createUser(UserData user) {
        return openSystemUsers().addUser().fill(created(user)).saveValid();
    }

    @AfterEach
    void cleanUpAndCloseBrowser() {
        try {
            for (String username : createdUsers) {
                SystemUsersPage.open(driver, baseUrl).deleteIfPresent(username);
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}