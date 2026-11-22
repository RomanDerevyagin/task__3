import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationFailTest extends BaseTest {

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
    }

    @Test
    public void authTest() {
        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickMainButtonAuth();
        ap.clickRegistrButton();
        ap.registrAuth("lol", "lol@test.ru", "12345");

        assertTrue(ap.pas().contains("Некорректный пароль"));
    }
}