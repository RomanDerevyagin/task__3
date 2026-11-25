import api.AuthApi;
import api.Login;
import api.User;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AuthPage;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationUserTest extends BaseTest {

    private static final String NAME = "lol";
    private static final String PASSWORD = "12345678";
    private static final String SHORT_PASSWORD = "12345";

    private String email;
    private AuthApi authApi;

    @BeforeEach
    @Step("Запуск браузера")
    void browser() {
        browserStart();
        authApi = new AuthApi();
        email = "reg_" + System.currentTimeMillis() + "@test.ru";
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    void registrationSuccess() {
        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickMainButtonAuth();
        ap.clickRegistrButton();
        ap.registrAuth(NAME, email, PASSWORD);

        assertTrue(ap.getEnterText().contains("Вход"));
    }

    @Test
    @DisplayName("Регистрация с некорректным паролем")
    void registrationFail() {
        AuthPage ap = new AuthPage(driver);
        HomePage hp = new HomePage(driver);

        hp.clickMainButtonAuth();
        ap.clickRegistrButton();
        ap.registrAuth(NAME, "lol_" + System.currentTimeMillis() + "@test.ru", SHORT_PASSWORD);

        assertTrue(ap.pas().contains("Некорректный пароль"));
    }

    @AfterEach
    @Step("Удаление пользователя и закрытие браузера")
    public void teardown() {
        Response login = authApi.login(new Login(email, PASSWORD));
        if (login.statusCode() == 200) {
            String token = login.jsonPath().getString("accessToken");
            authApi.deleteUser(token);
        }
        super.teardown();
    }
}