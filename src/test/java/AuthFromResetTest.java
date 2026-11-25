import api.AuthApi;
import api.User;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AuthPage;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthFromResetTest extends BaseTest {

    private static final String PASSWORD = "12345678";
    private static final String NAME = "test";

    private String email;
    private AuthApi authApi;

    @BeforeEach
    @Step("Создание пользователя и запуск браузера")
    void browser() {
        authApi = new AuthApi();
        email = "authfromreset_" + System.currentTimeMillis() + "@test.ru";
        authApi.register(new User(email, PASSWORD, NAME));
        browserStart();
    }

    @Test
    @DisplayName("Авторизация через страницу восстановления пароля")
    public void authTest() {
        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickMainButtonAuth();
        ap.clickResetButton();
        ap.clickLoginButton();
        ap.logAuth(email, PASSWORD);

        assertTrue(hp.getOrderButtonText().contains("Оформить заказ"));
    }

    @AfterEach
    @Step("Удаление пользователя и закрытие браузера")
    public void teardown() {
        String token = authApi.getAccessToken(email, PASSWORD);
        if (token != null) {
            authApi.deleteUser(token);
        }
        super.teardown();
    }
}