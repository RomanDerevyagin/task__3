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

public class ExitButtonTest extends BaseTest {

    private static final String PASSWORD = "12345678";
    private static final String NAME = "test";

    private String email;
    private AuthApi authApi;

    @BeforeEach
    @Step("Создание пользователя и запуск браузера")
    void browser() {
        authApi = new AuthApi();
        email = "exit_" + System.currentTimeMillis() + "@test.ru";
        authApi.register(new User(email, PASSWORD, NAME));
        browserStart();
    }

    @Test
    @DisplayName("Выход из аккаунта")
    public void authTest() {
        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickPersonalAccountButton();
        ap.logAuth(email, PASSWORD);
        hp.goToProfileDirectly();
        ap.clickExitButton();

        assertTrue(ap.getEnterText().contains("Вход"));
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