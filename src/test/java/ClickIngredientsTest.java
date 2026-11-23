import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClickIngredientsTest extends BaseTest {

    private HomePage hp;

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
        hp = new HomePage(driver);
    }

    @Test
    @DisplayName("Клик по вкладке 'Соусы' показывает заголовок 'Соусы'")
    void clickSousShowsSousTitle() {
        hp.clickSous();
        assertTrue(hp.isSousTitleVisible());
    }

    @Test
    @DisplayName("Клик по вкладке 'Начинки' показывает заголовок 'Начинки'")
    void clickNachinkiShowsNachinkiTitle() {
        hp.clickNachinki();
        assertTrue(hp.isNachinkiTitleVisible());
    }

    @Test
    @DisplayName("Клик по вкладке 'Булки' показывает заголовок 'Булки'")
    void clickBulkiShowsBulkiTitle() {
        hp.clickBulki();
        assertTrue(hp.isBulkiTitleVisible());
    }
}