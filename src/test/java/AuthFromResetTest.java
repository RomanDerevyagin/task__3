import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthFromResetTest extends BaseTest {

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
        ap.clickResetButton();
        ap.clickLoginButton();
        ap.logAuth("change@test.ru", "12345678");

        assertTrue(hp.getOrderButtonText().contains("Оформить заказ"));
    }
}