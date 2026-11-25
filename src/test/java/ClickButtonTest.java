import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AuthPage;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClickButtonTest extends BaseTest {

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
    }

    @Test
    @DisplayName("Навигация: личный кабинет → конструктор → личный кабинет → логотип")
    public void authTest() {
        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickPersonalAccountButton();
        assertTrue(ap.getEnterText().contains("Вход"));

        hp.clickConstructorButton();
        assertTrue(hp.getMainPageText().contains("Соберите бургер"));

        hp.clickPersonalAccountButton();
        assertTrue(ap.getEnterText().contains("Вход"));

        hp.clickLogo();
        assertTrue(hp.getMainPageText().contains("Соберите бургер"));
    }
}