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
    @DisplayName("Клик по вкладке 'Соусы'")
    void clickSousActivatesTab() {
        hp.clickSous();
        assertTrue(hp.isSousTabActive());
    }

    @Test
    @DisplayName("Клик по вкладке 'Начинки'")
    void clickNachinkiActivatesTab() {
        hp.clickNachinki();
        assertTrue(hp.isNachinkiTabActive());
    }

    @Test
    @DisplayName("Клик по вкладке 'Булки'")
    void clickBulkiActivatesTab() {
        hp.clickBulki();
        assertTrue(hp.isBulkiTabActive());
    }
}