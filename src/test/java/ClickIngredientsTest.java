import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClickIngredientsTest extends BaseTest {

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
    }

    @Test
    public void authTest() {
        HomePage hp = new HomePage(driver);

        hp.clickSous();
        assertTrue(hp.getSousText().contains("Соусы"));

        hp.clickNachinki();
        assertTrue(hp.getNachinkiText().contains("Начинки"));

        hp.clickBulki();
        assertTrue(hp.getBulkiText().contains("Булки"));
    }
}