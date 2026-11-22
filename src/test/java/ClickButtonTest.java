import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClickButtonTest extends BaseTest {

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
    }

    @Test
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