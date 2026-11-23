import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";
    protected WebDriver driver;

    protected void browserStart() {
        String browser = System.getProperty("browser", "chrome");
        Allure.addAttachment("Browser", browser);
        driver = WebDriverFactory.getDriver(browser);
        driver.get(BASE_URL);
    }

    @AfterEach
    @Step("Закрытие браузера")
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}